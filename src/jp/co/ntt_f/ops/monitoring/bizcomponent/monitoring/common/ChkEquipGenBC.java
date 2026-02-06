package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

import java.sql.SQLException;
import java.util.ArrayList;
// II-V1-5-3 追加行
import java.util.Collection;
import java.util.Iterator;
import java.util.HashMap;
// II-V1-5-3 追加行
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
// II-V1-5-3 追加行
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWII-1526SI 追加開始
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// CWII-1526SI 追加終了

/**
 * <p>[概 要] 地気端子／計測端子の有無および、装置現用チェック処理クラスです。</p>
 * <p>[詳 細] 編集用警報情報電文を元に、装置現用チェック処理する、現用でない装置の警報が存在すれば、当警報を削除する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6</p>
 * <p>[履 歴] 2010/10/27 故障管理ID:0001204 新規。</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 変更</p>
 * <p>[履 歴] 2012/08/24 CWII-1526 SI修正</p>
 * <p>[履 歴] 2012/08/31 CWII-1561 SI修正</p>
 * <p>[履 歴] 2012/09/11 CWII-1584 SI修正</p>
 * <p>Copyright(c) 2010,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/10/27 方 頴慧 初版
 * @author 2012/04/02 京谷 和浩 II-V1-5-3 変更
 * @author 2012/08/24 水野 陽一 CWII-1526 SIバグ修正
 * @author 2012/08/31 水野 陽一 CWII-1561 SIバグ修正
 * @author 2012/09/11 水野 陽一 CWII-1584 SIバグ修正
 */
public final class ChkEquipGenBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChkEquipGenBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    // II-V1-5-3 変更開始
    //private static final String FUNCTION_NAME = "装置現用チェック処理";
    private static final String FUNCTION_NAME = "地気端子／計測端子の有無および、装置現用チェック処理";
    // II-V1-5-3 変更終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ChkEquipGenBC.class);

    /**
     * 装置現用チェック用装置格納マップのキーです。
     * (警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制以外用)
     */
    public static final String SOTI_KEY = "SOTI_KEY";

    /**
     * 装置現用チェック用装置格納マップのキーです。
     *(警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制用)
     */
    public static final String SPECIAL_SOTI_KEY = "SPECIAL_SOTI_KEY";

    // II-V1-5-3 追加開始
    /**
     * 対象フラグ「有り」を示します。
     */
    public static final int FLG_TAISHO = 1;
    // II-V1-5-3 追加終了

    //CWII-1526 追加開始
    /**
     * クラス名です。
     */
    private static final String CLASSNAME = "ChkEquipGenBC.java";
    // CWII-1526 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ChkEquipGenBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 警報情報電文の取得
        MsgAlarmInfoBO receivedMessage = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
                  = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // ＤＢコネクション取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        // 装置現用チェック用装置格納マップの取得
        // (警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制以外用)
        HashMap sotiChkMap = (HashMap)context.get(SOTI_KEY);

        // 装置現用チェック用装置格納マップの取得
        // (警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制用)
        HashMap specialSotiChkMap = (HashMap)context.get(SPECIAL_SOTI_KEY);

        // 検索処理を実行するＤＡＯオブジェクトです。
        AbstractSelectDAO selectDao = null;

        // 警報情報電文より電文種別を取得
        MsgKind msgKind = receivedMessage.getMsgKind();

        try {

            // II-V1-5-3 変更開始
            //if (msgKind.isGroundChg() || msgKind.isGroundInit() || msgKind.isMeasChg()
            //        || msgKind.isMeasInit() || msgKind.isSnmpGroundChg()) {
            //    // 削除済監視装置取得DAOを生成する
            //    selectDao = new DelSotiFromSotiGetDAO();
            // CWII-1584SI 変更開始
            // // 電文種別が地気変化または、地気初期または、SNMP地気変化の場合
            // if (msgKind.isGroundChg() || msgKind.isGroundInit() || msgKind.isSnmpGroundChg()) {
            // 電文種別が地気変化または、地気初期の場合
            if (msgKind.isGroundChg() || msgKind.isGroundInit()) {
            // CWII-1584SI 変更終了
                // 地気端子の有無チェック
                checkChikiTermNo(conn, editMsgAlarmInfoBO);
                return;
            // 電文種別が計測しきい値逸脱初期または、計測しきい値逸脱変化の場合
            } else if (msgKind.isMeasInit() || msgKind.isMeasChg()) {
                // 計測端子の有無チェック
                checkKeisokuTermNo(conn, editMsgAlarmInfoBO);
                return;
            // II-V1-5-3 変更終了
            // CWII-1584SI 追加開始
            // 電文種別がSNMP地気変化の場合
            } else if (msgKind.isSnmpGroundChg()) {
                // SNMP地気変化の現用チェック
                checkSnmpChiki(conn, editMsgAlarmInfoBO);
                return;
            // CWII-1584SI 追加終了
            } else if (msgKind.isRegulation() || msgKind.isREComm()) {
                // 削除済情報転送装置取得DAOを生成する
                selectDao = new DelSotiFromXferGetDAO();
            } else if (msgKind.isSubstrtTrbl() || msgKind.isMureComm()) {
                // 削除済センタ接続装置取得DAOを生成する
                selectDao = new DelSotiFromCenDivGetDAO();
            } else if (msgKind.isUnitComm()) {
                // 削除済情報転送装置ユニット取得DAOを生成する
                selectDao = new DelSotiFromXferUnitGetDAO();
            } else {
                // 処理終了
                return;
            }

            // パラメータBOです。
            DelSotiGetBO delSotiGetbo = new DelSotiGetBO();    // 削除済装置取得用
            // 全警報の装置現用チェック検索結果を格納
            ArrayList ret = new ArrayList();

            // 装置現用チェックマップ(警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制以外用)に情報が存在している場合
            if (!sotiChkMap.isEmpty()) {

                // 装置現用チェック用マップ(警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制以外用)
                // に保存されたすべての警報情報がパラメータになります。
                ArrayList keihoList = new ArrayList(sotiChkMap.values());
                delSotiGetbo.setKeihoList(keihoList);

                // 生成した検索ＤＡＯを実行する
                ret = (ArrayList)selectDao.select(conn, delSotiGetbo);
            }

            // 装置現用チェックマップ(警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制用)に情報が存在している場合
            if (specialSotiChkMap != null && !specialSotiChkMap.isEmpty()) {

                if (MHH.isDebug()) {
                    MHH.debug("警報種別ＣＤ：ＲＥ試験中警報、警報識別詳細ＣＤ：ＲＥ通信異常、また業務規制の警報情報："
                            + specialSotiChkMap.values());
                }
                // 装置現用チェック用ＤＡＯを生成する
                selectDao = new DelSotiFromXferGetDAO();
                // 装置現用チェック用マップ(警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、また業務規制用)
                // に保存された警報情報がパラメータになります。
                ArrayList  rekeihoList = new ArrayList(specialSotiChkMap.values());
                delSotiGetbo.setKeihoList(rekeihoList);
                // 検索ＤＡＯを実行する
                ArrayList specialRet = (ArrayList)selectDao.select(conn, delSotiGetbo);
                // 検索結果がある場合（装置ＩＤが現用でない）
                if (!specialRet.isEmpty()) {
                    // 警報種別がＲＥ試験中、警報識別詳細ＣＤがＲＥ通信異常、
                    // また業務規制以外警報現用装置チェックした結果に追加
                    ret.add(specialRet.get(0));
                }
            }

            // 現用でない装置が取得されない場合、当処理を終了する
            if (ret.isEmpty()) {

                if (MHH.isDebug()) {
                    MHH.debug("現用でない装置情報がが取得されないため、処理を終了する");
                }
                // 当処理を終了する
                return;
            }

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // 以下、警報数分だけ繰り返す
            Iterator it = editAlarmInfoList.iterator();
            while (it.hasNext()) {
                AbstractEditAlarmInfoGroup editAlarmInfoGroup = (AbstractEditAlarmInfoGroup)it.next();
                // 当警報の装置ＩＤを取得
                SotiId sotiId = editAlarmInfoGroup.getAlarmInfoGroup().getSotiId();
                if (ret.contains(sotiId.getValue())) {
                    //装置が現用でない警報を削除する
                    it.remove();
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("編集用警報情報電文装置現用チェック後警報" + editMsgAlarmInfoBO);
            }

            // 装置現用チェック後警報一覧の警報が０件の場合
            if (editAlarmInfoList.isEmpty()) {

                if (MHH.isDebug()) {
                    MHH.debug("装置現用チェック後警報一覧の警報が０件ため、処理を終了する");
                }
                // EscapeBusinessComponentExceptionにより、処理を終了する
                throw new EscapeBusinessComponentException();
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 地気端子の有無チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/03/21 II-V1-5-3 対応により追加。
     *            2012/08/24 CWII-1526 SIバグ修正。
     *            2012/08/31 CWII-1561 SIバグ修正。</p>
     * @param conn ＤＢコネクション
     * @param editMsgAlarmInfoBO 編集用警報情報電文
     * @throws SQLException SQL例外の場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    private void checkChikiTermNo(DBConnection conn, EditMsgAlarmInfoBO editMsgAlarmInfoBO)
        throws SQLException, EscapeBusinessComponentException {

        // 地気Ｅｎより当該ＲＥの警報情報をすべて取得する
        ChikiGetDAO dao = new ChikiGetDAO();
        Collection ret = dao.select(conn, editMsgAlarmInfoBO);

        // ループ中で使用する変数を宣言する
        // 個別の警報情報
        AbstractEditAlarmInfoGroup editAlarmInfoGroup = null;
        // 共通警報情報
        AbstractAlarmInfoGroup alarmInfoGroup = null;
        // 警報内容コード
        int keihouCdVal = 0;
        // 警報種別コード
        short keihouSbtCdVal = 0;
        // 警報有無フラグ
        boolean exists = false;
        // 装置IDに紐づく警報情報格納BO
        TermNoCheckBO chkbo  = null;
        // 装置IDに紐づく警報リスト
        List list  = null;
        // 装置IDに紐づく警報個数
        int size = 0;
        // 地気情報格納BO
        ChikiGetBO record = null;

        // 警報情報リスト取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();
        Iterator it = editAlarmInfoList.iterator();
        while (it.hasNext()) {
            editAlarmInfoGroup = (AbstractEditAlarmInfoGroup)it.next();
            alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            keihouCdVal = alarmInfoGroup.getKeihouCd().getValue();  // 警報内容ＣＤ
            keihouSbtCdVal = alarmInfoGroup.getKeihouSbtCd().getValue();  // 警報種別ＣＤ
            exists = false;
            chkbo = getTermNoCheck(ret, alarmInfoGroup.getSotiId().getValue()); // 監視装置ＩＤ
            list = chkbo.getKeihoList();
            size = list.size();

            // 地気変化通知の場合
            if (alarmInfoGroup.getKeihoSibtCd().isGround()) {
                // CWII-1526SI 変更開始
                //for (int i = 0; i < size && !exists; i++) {
                //    record = (ChikiGetBO)list.get(i);
                //    if (keihouCdVal == record.getKeihouCd() &&    // 警報内容ＣＤ
                //        keihouSbtCdVal == record.getKeihouSbtCd() // 警報種別ＣＤ
                //        ) {
                //        exists = true;
                //    }
                //}

                if (MHH.isDebug()) {
                    MHH.debug("警報種別ＣＤ【" + keihouSbtCdVal + "】");
                }
                // 警報種別ＣＤが１００（ＲＥ試験中）以外の場合
                if (KeihouSbtCdConstants.RE_TESTING != keihouSbtCdVal) {
                    for (int i = 0; i < size && !exists; i++) {
                        record = (ChikiGetBO)list.get(i);
                        if (keihouCdVal == record.getKeihouCd() &&    // 警報内容ＣＤ
                            keihouSbtCdVal == record.getKeihouSbtCd() // 警報種別ＣＤ
                            ) {
                            exists = true;
                        }
                    }
                // 警報種別ＣＤが１００（ＲＥ試験中）の場合
                } else {
                    // CWII-1561SI 変更開始
                    // 警報情報の情報転送装置ＩＤを元に情報転送装置Ｅｎを検索した結果で分岐
                    // if (checkGenXfer(conn, alarmInfoGroup.getXferId().getValue())) {
                    // 現用であるレコードが存在するため 電文から警報を削除しない
                    //     exists = true;
                    // }
                    // 情報転送装置検索結果メッセージ
                    String checkGenMsg = "現用でないＲＥ試験中警報です。";

                    // 警報情報の情報転送装置ＩＤを元に情報転送装置Ｅｎを検索した結果で分岐
                    if (checkGenXfer(conn, alarmInfoGroup.getXferId().getValue())) {
                        // 現用であるレコードが存在するため 電文から警報を削除しない
                        exists = true;
                        checkGenMsg = "現用のＲＥ試験中警報です。";
                    }

                    if (MHH.isDebug()) {
                        MHH.debug(checkGenMsg + " 情報転送装置ＩＤ {A_XFER_ID=" + alarmInfoGroup.getXferId().getValue() + "}");
                    }
                    // CWII-1561SI 変更終了
                }
                //  CWII-1526SI 変更終了

            // 時間しきい値１警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isTimeThrhld()
                && alarmInfoGroup.getKeihoSistCd().isTimeThrhld1()) {
                for (int i = 0; i < size && !exists; i++) {
                    record = (ChikiGetBO)list.get(i);
                    if (FLG_TAISHO == record.getTm1Flg() &&          // 対応フラグの有無
                        keihouCdVal == record.getKeihouCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == record.getTm1KeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 時間しきい値２警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isTimeThrhld()
                && alarmInfoGroup.getKeihoSistCd().isTimeThrhld2()) {
                for (int i = 0; i < size && !exists; i++) {
                    record = (ChikiGetBO)list.get(i);
                    if (FLG_TAISHO == record.getTm2Flg() &&          // 対応フラグの有無
                        keihouCdVal == record.getKeihouCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == record.getTm2KeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            }
            // 地気Ｅｎから取得したレコードに対応する警報情報がない場合は、電文から警報を削除する
            if (!exists) {
                MHH.debug("地気Ｅｎから取得したレコードに対応する警報情報がないため、電文から警報を削除する");
                it.remove();
            }
        }

        // 装置現用チェック後警報一覧の警報が０件の場合
        if (editAlarmInfoList.isEmpty()) {
            MHH.debug("装置現用チェック後警報一覧の警報が０件ため、処理を終了する");
            // EscapeBusinessComponentExceptionにより、処理を終了する
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 計測端子の有無チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/03/21 II-V1-5-3 対応により追加。
     *            2012/08/31 CWII-1561 SIバグ修正。</p>
     * @param conn ＤＢコネクション
     * @param editMsgAlarmInfoBO 編集用警報情報電文
     * @throws SQLException SQL例外の場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    private void checkKeisokuTermNo(DBConnection conn, EditMsgAlarmInfoBO editMsgAlarmInfoBO)
        throws SQLException, EscapeBusinessComponentException {

        // 計測Ｅｎより当該ＲＥの警報情報をすべて取得する
        KeisokuGetDAO dao = new KeisokuGetDAO();
        Collection ret = dao.select(conn, editMsgAlarmInfoBO);

        // ループ中で使用する変数を宣言する
        // 個別の警報情報
        AbstractEditAlarmInfoGroup editAlarmInfoGroup = null;
        // 共通警報情報
        AbstractAlarmInfoGroup alarmInfoGroup = null;
        // 警報内容コード
        int keihouCdVal = 0;
        // 警報種別コード
        short keihouSbtCdVal = 0;
        // 警報有無フラグ
        boolean exists = false;
        // 装置IDに紐づく警報情報格納BO
        TermNoCheckBO chkbo = null;
        // 装置IDに紐づく警報リスト
        List list = null;
        // 装置IDに紐づく警報個数
        int size = 0;
        // 計測情報格納BO
        KeisokuGetBO record = null;

        // 警報情報リスト取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();
        Iterator it = editAlarmInfoList.iterator();
        while (it.hasNext()) {
            editAlarmInfoGroup = (AbstractEditAlarmInfoGroup)it.next();
            alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();
            keihouCdVal = alarmInfoGroup.getKeihouCd().getValue();
            keihouSbtCdVal = alarmInfoGroup.getKeihouSbtCd().getValue();
            exists = false;
            chkbo = getTermNoCheck(ret, alarmInfoGroup.getSotiId().getValue()); // 監視装置ＩＤ
            list = chkbo.getKeihoList();
            size = list.size();
            // 監視上限しきい値警報の場合
            if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isMonitorMaxThrhld()) {
                for (int i = 0; i < size && !exists; i++) {
                    record = (KeisokuGetBO)list.get(i);
                    if (FLG_TAISHO == record.getKnUpFlg() &&          // 対応フラグの有無
                        keihouCdVal == record.getKeisokuCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == record.getKnUpKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 監視下限しきい値警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isMonitorMinThrhld()) {
                for (int i = 0; i < size && !exists; i++) {
                    record = (KeisokuGetBO)list.get(i);
                    if (FLG_TAISHO == record.getKnDnFlg() &&          // 対応フラグの有無
                        keihouCdVal == record.getKeisokuCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == record.getKnDnKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 保全上限しきい値警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isPreserveMaxThrhld()) {
                for (int i = 0; i < size && !exists; i++) {
                    record = (KeisokuGetBO)list.get(i);
                    if (FLG_TAISHO == record.getHzUpFlg() &&          // 対応フラグの有無
                        keihouCdVal == record.getKeisokuCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == record.getHzUpFlgKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 保全下限しきい値警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isPreserveMinThrhld()) {
                for (int i = 0; i < size && !exists; i++) {
                    record = (KeisokuGetBO)list.get(i);
                    if (FLG_TAISHO == record.getHzDnFlg() &&          // 対応フラグの有無
                        keihouCdVal == record.getKeisokuCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == record.getHzDnFlgKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // CWII-1561SI 変更開始
            //}
            // 警報識別ＣＤが５：通信異常警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isCommTrbl()) {
                // 情報転送装置検索結果メッセージ
                String checkGenMsg = "現用でない通信異常警報です。";

                // 警報情報の情報転送装置ＩＤを元に情報転送装置Ｅｎを検索した結果で分岐
                if (checkGenXfer(conn, alarmInfoGroup.getXferId().getValue())) {
                    // 現用であるレコードが存在するため 電文から警報を削除しない
                    exists = true;
                    checkGenMsg = "現用の通信異常警報です。";
                }

                if (MHH.isDebug()) {
                    MHH.debug(checkGenMsg + " 情報転送装置ＩＤ {A_XFER_ID=" + alarmInfoGroup.getXferId().getValue() + "}");
                }
            }
            // CWII-1561SI 変更終了
            // 計測Ｅｎから取得したレコードに対応する警報情報がない場合は、電文から警報を削除する
            if (!exists) {
                MHH.debug("計測Ｅｎから取得したレコードに対応する警報情報がないため、電文から警報を削除する");
                it.remove();
            }
        }

        // 装置現用チェック後警報一覧の警報が０件の場合
        if (editAlarmInfoList.isEmpty()) {
            MHH.debug("装置現用チェック後警報一覧の警報が０件ため、処理を終了する");
            // EscapeBusinessComponentExceptionにより、処理を終了する
            throw new EscapeBusinessComponentException();
        }
    }

    // CWII-1584SI 追加開始
    /**
     * <p>[概 要] SNMP地気変化の現用チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/09/11 CWII-1584 SIバグ修正。</p>
     * @param conn ＤＢコネクション
     * @param editMsgAlarmInfoBO 編集用警報情報電文
     * @throws SQLException SQL例外の場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    private void checkSnmpChiki(DBConnection conn, EditMsgAlarmInfoBO editMsgAlarmInfoBO)
        throws SQLException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("【SNMP地気変化の現用チェック処理開始】");
        }

        // 地気Ｅｎより当該監視装置の警報情報をすべて取得する
        SnmpChikiGetDAO snmpChikiGetDao = new SnmpChikiGetDAO();
        List chikiList = (List)snmpChikiGetDao.select(conn, editMsgAlarmInfoBO);

        // 計測Ｅｎより当該監視装置の警報情報をすべて取得する
        SnmpKeisokuGetDAO snmpKeisokuGetDao = new SnmpKeisokuGetDAO();
        List keisokuList = (List)snmpKeisokuGetDao.select(conn, editMsgAlarmInfoBO);

        // 地気Ｅｎから取得した警報情報リスト数
        int chikiSize = chikiList.size();

        // 計測Ｅｎから取得した警報情報リスト数
        int keisokuSize = keisokuList.size();

        if (MHH.isDebug()) {
            MHH.debug("地気Enから取得した警報情報：" + chikiSize + "件 [" + chikiList.toString() + "]");
            MHH.debug("計測Enから取得した警報情報：" + keisokuSize + "件 [" + keisokuList.toString() + "]");
        }

        // ループ中で使用する変数を宣言する
        // 個別の警報情報
        AbstractEditAlarmInfoGroup editAlarmInfoGroup = null;
        // 共通警報情報
        AbstractAlarmInfoGroup alarmInfoGroup = null;
        // 警報内容コード
        int keihouCdVal = 0;
        // 警報種別コード
        short keihouSbtCdVal = 0;
        // 警報有無フラグ
        boolean exists = false;
        // 地気情報格納BO
        ChikiGetBO chikiRecord = null;
        // 計測情報格納BO
        KeisokuGetBO keisokuRecord = null;

        // 警報情報リスト取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();
        Iterator it = editAlarmInfoList.iterator();
        while (it.hasNext()) {
            editAlarmInfoGroup = (AbstractEditAlarmInfoGroup)it.next();
            alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            if (MHH.isDebug()) {
                MHH.debug("編集用警報情報電文から取得した警報情報：[" + alarmInfoGroup.toString() + "]");
                MHH.debug("警報識別ＣＤ：[" + alarmInfoGroup.getKeihoSibtCd().getValue() + "]");
                MHH.debug("警報識別詳細ＣＤ：[" + alarmInfoGroup.getKeihoSistCd().getValue() + "]");
            }

            keihouCdVal = alarmInfoGroup.getKeihouCd().getValue();        // 警報内容ＣＤ
            keihouSbtCdVal = alarmInfoGroup.getKeihouSbtCd().getValue();  // 警報種別ＣＤ
            exists = false;

            // 地気変化通知の場合
            if (alarmInfoGroup.getKeihoSibtCd().isGround()) {
                for (int i = 0; i < chikiSize && !exists; i++) {
                    chikiRecord = (ChikiGetBO)chikiList.get(i);
                    if (keihouCdVal == chikiRecord.getKeihouCd() &&    // 警報内容ＣＤ
                        keihouSbtCdVal == chikiRecord.getKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 時間しきい値１警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isTimeThrhld()
                && alarmInfoGroup.getKeihoSistCd().isTimeThrhld1()) {
                for (int i = 0; i < chikiSize && !exists; i++) {
                    chikiRecord = (ChikiGetBO)chikiList.get(i);
                    if (FLG_TAISHO == chikiRecord.getTm1Flg() &&          // 対象フラグの有無
                        keihouCdVal == chikiRecord.getKeihouCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == chikiRecord.getTm1KeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 時間しきい値２警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isTimeThrhld()
                && alarmInfoGroup.getKeihoSistCd().isTimeThrhld2()) {
                for (int i = 0; i < chikiSize && !exists; i++) {
                    chikiRecord = (ChikiGetBO)chikiList.get(i);
                    if (FLG_TAISHO == chikiRecord.getTm2Flg() &&          // 対象フラグの有無
                        keihouCdVal == chikiRecord.getKeihouCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == chikiRecord.getTm2KeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }

            // 監視上限しきい値警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isMonitorMaxThrhld()) {
                for (int i = 0; i < keisokuSize && !exists; i++) {
                    keisokuRecord = (KeisokuGetBO)keisokuList.get(i);
                    if (FLG_TAISHO == keisokuRecord.getKnUpFlg() &&          // 対象フラグの有無
                        keihouCdVal == keisokuRecord.getKeisokuCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == keisokuRecord.getKnUpKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 監視下限しきい値警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isMonitorMinThrhld()) {
                for (int i = 0; i < keisokuSize && !exists; i++) {
                    keisokuRecord = (KeisokuGetBO)keisokuList.get(i);
                    if (FLG_TAISHO == keisokuRecord.getKnDnFlg() &&          // 対象フラグの有無
                        keihouCdVal == keisokuRecord.getKeisokuCd() &&       // 警報内容ＣＤ
                        keihouSbtCdVal == keisokuRecord.getKnDnKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 保全上限しきい値警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isPreserveMaxThrhld()) {
                for (int i = 0; i < keisokuSize && !exists; i++) {
                    keisokuRecord = (KeisokuGetBO)keisokuList.get(i);
                    if (FLG_TAISHO == keisokuRecord.getHzUpFlg() &&             // 対象フラグの有無
                        keihouCdVal == keisokuRecord.getKeisokuCd() &&          // 警報内容ＣＤ
                        keihouSbtCdVal == keisokuRecord.getHzUpFlgKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }
            // 保全下限しきい値警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()
                && alarmInfoGroup.getKeihoSistCd().isPreserveMinThrhld()) {
                for (int i = 0; i < keisokuSize && !exists; i++) {
                    keisokuRecord = (KeisokuGetBO)keisokuList.get(i);
                    if (FLG_TAISHO == keisokuRecord.getHzDnFlg() &&             // 対象フラグの有無
                        keihouCdVal == keisokuRecord.getKeisokuCd() &&          // 警報内容ＣＤ
                        keihouSbtCdVal == keisokuRecord.getHzDnFlgKeihouSbtCd() // 警報種別ＣＤ
                        ) {
                        exists = true;
                    }
                }

            // 通信異常警報の場合
            } else if (alarmInfoGroup.getKeihoSibtCd().isCommTrbl()) {
                // 警報情報の監視装置ＩＤを元に監視装置Ｅｎを検索した結果で分岐
                if (checkGenSoti(conn, alarmInfoGroup.getSotiId().getValue())) {
                    // 現用であるレコードが存在するため 電文から警報を削除しない
                    exists = true;
                }

                if (MHH.isDebug()) {
                    if (exists) {
                        MHH.debug("現用の監視装置からの通信異常警報です。"
                                + " 監視装置ＩＤ [A_SOTI_ID=" + alarmInfoGroup.getSotiId().getValue() + "]");
                    } else {
                        MHH.debug("現用でない監視装置からの通信異常警報です。"
                                + " 監視装置ＩＤ [A_SOTI_ID=" + alarmInfoGroup.getSotiId().getValue() + "]");
                    }
                }
            }

            // 地気Ｅｎ、計測Ｅｎから取得したレコードに対応する警報情報がない場合は、電文から警報を削除する
            if (!exists) {
                MHH.debug("地気Ｅｎ、計測Ｅｎから取得したレコードに対応する警報情報がないため、電文から警報を削除する。");
                it.remove();
            }
        }

        // 装置現用チェック後警報一覧の警報が０件の場合
        if (editAlarmInfoList.isEmpty()) {
            MHH.debug("【SNMP地気変化の現用チェック処理】装置現用チェック後警報一覧の警報が０件ため、処理を終了する");
            // EscapeBusinessComponentExceptionにより、処理を終了する
            throw new EscapeBusinessComponentException();
        }

        if (MHH.isDebug()) {
            MHH.debug("【SNMP地気変化の現用チェック処理終了】");
        }

    }
    // CWII-1584SI 追加終了

    /**
     * <p>[概 要] 監視装置ＩＤに紐付く検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/03/21 II-V1-5-3 対応により追加。</p>
     * @param ret 警報情報
     * @param sotiId 監視装置ＩＤ
     * @return 地気端子／計測端子の有無チェック情報
     */
    private TermNoCheckBO getTermNoCheck(Collection ret, String sotiId) {
        Iterator db = ret.iterator();
        while (db.hasNext()) {
            TermNoCheckBO chkbo = (TermNoCheckBO)db.next();
            if (sotiId.equals(chkbo.getSotiId())) {
                return chkbo;
            }
        }
        // 見つからない場合は空のオブジェクトを返却します。
        return new TermNoCheckBO();
    }

    // CWII-1526SI 追加開始
    /**
     * <p>[概 要] 情報転送装置検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/08/24 CWII-1526SI 修正により追加。
     *            2012/08/31 CWII-1561SI 修正により変更。</p>
     * @param conn ＤＢコネクション
     * @param xferId 情報転送装置ＩＤ
     * @return true  現用のレコードが存在する場合
     *         false 現用のレコードが存在しない場合
     * @throws SQLException SQL例外の場合
     */
    private boolean checkGenXfer(DBConnection conn , String xferId) throws SQLException {

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment("INDEX(E_XFER E_XFER_N7) <ks:" + CLASSNAME + ":sel> ");

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_XFER_ID").equal(xferId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        SelectClause select = new SelectClause();
        select.column("A_XFER_RID");

        List list = (List)SimpleSQLExecuter.select(conn, "E_XFER", select, where, hint);

        if (list.size() > 0) {
            // CWII-1561SI 削除開始
            // if (MHH.isDebug()) {
            //     MHH.debug("現用のＲＥ試験中警報です。 情報転送装置履歴ＩＤ" + list.get(0) + "/ 情報転送装置ＩＤ {A_XFER_ID=" + xferId + "}");
            // }
            // CWII-1561SI 削除終了
            return true;
        } else {
            // CWII-1561SI 削除開始
            // if (MHH.isDebug()) {
            //     MHH.debug("現用でないＲＥ試験中警報です。 情報転送装置履歴ＩＤ{A_XFER_RID=}/ 情報転送装置ＩＤ {A_XFER_ID=" + xferId + "}");
            // }
            // CWII-1561SI 削除終了
            return false;
        }
    }
    // CWII-1526SI 追加終了

    // CWII-1584SI 追加開始
    /**
     * <p>[概 要] 監視装置検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/09/11 CWII-1584 SIバグ修正。</p>
     * @param conn ＤＢコネクション
     * @param sotiId 監視装置ＩＤ
     * @return true  現用のレコードが存在する場合
     *         false 現用のレコードが存在しない場合
     * @throws SQLException SQL例外の場合
     */
    private boolean checkGenSoti(DBConnection conn , String sotiId) throws SQLException {

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment("INDEX(E_SOTI E_SOTI_N1) <ks:" + CLASSNAME + "-02:sel> ");

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        SelectClause select = new SelectClause();
        select.column("A_KSOUCHI_RID");

        List list = (List)SimpleSQLExecuter.select(conn, "E_SOTI", select, where, hint);

        // レコードが存在した場合：現用である(TRUE) / 存在しない場合：現用でない(FALSE)
        return !list.isEmpty();
    }
    // CWII-1584SI 追加終了

}

/*
 * $Log: ChkEquipGenBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
