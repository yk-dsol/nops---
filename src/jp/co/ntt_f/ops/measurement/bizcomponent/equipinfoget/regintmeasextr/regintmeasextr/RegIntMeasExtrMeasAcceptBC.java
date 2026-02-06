package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0118FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0118FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
// 故障管理ID:0001086 追加行
import jp.co.ntt_f.ops.common.util.db.DBLockCheckUtil;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr.RegIntMeasExtrInfoCommonBO.RegIntMeasExtrInfoCommonGroup;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpRegIntMeasExtrInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測採取計測受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0114 PT 対応。</p>
 * <p>[履 歴] 2005/12/13 CWK2-0296 PT 対応。</p>
 * <p>[履 歴] 2006/04/05 CWK2-0387 PT, CWK2-0129 SI4 対応。</p>
 * <p>[履 歴] 2006/05/02 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2006/09/21 CWK2-0118 FC2 対応。</p>
 * <p>[履 歴] 2010/02/15 故障管理ID:0001086 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/04/05 藤本 薫 CWK2-0387 PT, CWK2-0129 SI4 バグ修正
 * @author 2006/05/02 野崎 啓史 CWK2-0023 SP 機能改善
 * @author 2006/09/21 野崎 啓史 CWK2-0118 FC2 故障対応
 * @author 2010/02/15 原口 雅則 故障管理ID:0001086 故障対応
 */
public final class RegIntMeasExtrMeasAcceptBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasExtrMeasAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = RegIntMeasExtrConstants.FUNCTION_NAME_MEAS;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasExtrMeasAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasExtrMeasAcceptBC.class);

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String ERR_DB = "LZ00108";

    // 故障管理ID:0001086 追加開始
    /**
     * リソース・ビジー時のメッセージIDです。
     */
    private static final String MESSAGE_ID_RESOURCE_BUSY = "LC11001";
    // 故障管理ID:0001086 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasExtrMeasAcceptBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 定間隔計測採取計測受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測採取計測受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測採取計測受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 電文取得
            IEisMessage msg = (IEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // SNMP定間隔計測採取情報電文かどうか
            boolean isSnmp = false;

            // 共通情報格納オブジェクト
            RegIntMeasExtrInfoCommonBO recvBO = null;
            String messageId = msg.getMessageId();
            if (messageId.equals(SnmpRegIntMeasExtrInfoBO.MESSAGE_ID.getValue())) {
                // SNMP定間隔計測採取情報電文を受信
                isSnmp = true;
                recvBO = new RegIntMeasExtrInfoCommonBO((SnmpRegIntMeasExtrInfoBO)msg);

            } else if (messageId.equals(RegIntMeasExtrInfoBO.MESSAGE_ID.getValue())) {
                // 定間隔計測採取情報電文を受信
                recvBO = new RegIntMeasExtrInfoCommonBO((RegIntMeasExtrInfoBO)msg);
            }

            if (recvBO.getGroupList().length == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("受信電文に繰り返しが存在しない");
                }
                return;
            }

            // 定間隔計測管理ID
            long teikanKid = NullValueConstants.LONG_NULL;

            if (!isSnmp) {
                // 定間隔計測採取情報電文の場合
                // 情報転送装置IDから定間隔計測管理IDを取得
                Iterator teikanKidIt = getTeikanKid(conn, recvBO.getXferId(), false);
                if (teikanKidIt.hasNext()) {
                    // 結果は全て同じ定間隔計測管理IDが取れるので、一件目のみ取得する
                    teikanKid = SimpleSQLExecuterUtil.getLongNull
                                (((HashMap)teikanKidIt.next()).get("A_TEIKAN_KID"));

                    // CWK2-0023SP 追加開始
                    // 定間隔計測値及び要求管理が取得できない場合
                    if (isLockFail(conn, teikanKid, recvBO.getUserId())
                            && isNoTeikanKid(conn, teikanKid)) {
                        // 処理を終了する。
                        return;
                    }
                    // CWK2-0023SP 追加終了

                } else {
                    // エラーログを出力して終了
                    writeDBErrorLog(recvBO.getUserId(), "E_REQUEST",
                                    "A_XFER_ID = "
                                    + recvBO.getXferId() // 情報転送装置ID
                                    + ", A_YOUKYU_SBT = "
                                    + YoukyuSbtConstants.REG_INT_MEASUREMENT);
                    // 処理を終了する。
                    return;
                }
            }

            // CWK2-0023SP 追加開始
            List errSotiList = new ArrayList();
            // CWK2-0023SP 追加終了

            MonitorEquipGetBO equipBO = null;
            MeasUnitBO unitBO = null;
            // 監視装置IDごとに処理
            RegIntMeasValDeleteDAO delDAO = new RegIntMeasValDeleteDAO(recvBO.getUserId());
            for (int i = 0; i < recvBO.getGroupList().length; i++) {

                RegIntMeasExtrInfoCommonGroup group = recvBO.getGroupList()[i];

                // CWK2-0023SP 追加開始
                if (isSnmp && errSotiList.contains(group.getSotiId())) {
                    // 要求管理が存在しなかった等でエラーとなった監視装置の場合、次を処理
                    if (MHH.isDebug()) {
                        MHH.debug("＊処理対象外監視装置：" + group.getSotiId());
                    }
                    continue;
                }
                // CWK2-0023SP 追加終了

                if (i == 0 || !group.getSotiId().equals(recvBO.getGroupList()[i - 1].getSotiId())) {
                    // 最初のレコードの場合、または前のレコードと監視装置IDが異なる場合
                    // 監視装置情報取得
                    equipBO = getMonitorEquipBO(conn, recvBO.getUserId(), group.getSotiId());
                }

                if (equipBO == null) {
                    // データが取得できなかった場合は次の監視装置IDを処理
                    continue;
                }

                // CWK2-0387PT 修正開始
                // if (i == 0 || group.getKeisokutaniCd() != recvBO.getGroupList()[i - 1].getKeisokutaniCd()) {
                //     // 最初のレコードの場合、または前のレコードと計測単位CDが異なる場合
                if (i == 0 || group.getKeisokutaniCd() != recvBO.getGroupList()[i - 1].getKeisokutaniCd()
                  || unitBO == null) {
                    // 最初のレコードの場合、前のレコードと計測単位CDが異なる場合、
                    // または検索済の計測単位情報が存在しない場合
                // CWK2-0387PT 修正終了

                    // 計測単位情報取得
                    unitBO = getMeasUnitBO(conn, group.getKeisokutaniCd());
                }

                // 計測内容情報取得
                MeasContentsBO contentsBO = getMeasContentsBO(conn, group.getKeisokuCd());

                // CWK2-0023SP 修正開始
                // if (isSnmp) {
                if (isSnmp && (i == 0 || !group.getSotiId().equals(recvBO.getGroupList()[i - 1].getSotiId()))) {
                // CWK2-0023SP 修正終了
                    // SNMP定間隔計測採取情報電文の場合
                    // 監視装置IDから定間隔計測管理IDを取得
                    Iterator teikanKidIt = getTeikanKid(conn, group.getSotiId(), true);
                    if (teikanKidIt.hasNext()) {
                        // 結果は全て同じ定間隔計測管理IDが取れるので、一件目のみ取得する
                        teikanKid = SimpleSQLExecuterUtil.getLongNull
                                    (((HashMap)teikanKidIt.next()).get("A_TEIKAN_KID"));

                        // CWK2-0023SP 追加開始
                        // 定間隔計測値及び要求管理が取得できない場合
                        if (isLockFail(conn, teikanKid, recvBO.getUserId())
                                && isNoTeikanKid(conn, teikanKid)) {
                            // 処理対象外監視装置リストに追加し、次の監視装置を処理する。
                            errSotiList.add(group.getSotiId());
                            continue;
                        }
                        // CWK2-0023SP 追加終了

                    } else {
                        // エラーログを出力して終了
                        writeDBErrorLog(recvBO.getUserId(), "E_REQUEST",
                                        "A_SOTI_ID = "
                                        + group.getSotiId() // 監視装置ID
                                        + ", A_YOUKYU_SBT = "
                                        + YoukyuSbtConstants.REG_INT_MEASUREMENT);
                        // 処理を終了する。
                        // CWK2-0023SP 修正開始
                        // return;
                        errSotiList.add(group.getSotiId());
                        continue;
                        // CWK2-0023SP 修正終了
                    }
                }

                // 定間隔計測値存在チェック
                if (isExistRegIntMeasValue(conn, group.getSotiId(), group.getKeisokuCd())) {
                    // 定間隔計測値更新
                    updateRegIntMeasValue(conn, recvBO, group, equipBO, unitBO, contentsBO, teikanKid);
                } else {
                    // 定間隔計測値登録
                    insertRegIntMeasValue(conn, recvBO, group, equipBO, unitBO, contentsBO, teikanKid);
                }

                // 定間隔計測値削除
                RegIntMeasValDeleteBO delBO = new RegIntMeasValDeleteBO();
                delBO.setSotiId(group.getSotiId());
                delDAO.delete(conn, delBO);
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ParseException e) {
            // 採取時刻が不正
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視装置情報を取得します。</p>
     * <p>[詳 細] 監視装置情報が取得ができかった場合はnullを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @return 監視装置情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private MonitorEquipGetBO getMonitorEquipBO(DBConnection conn, String userId, String sotiId)
                                                                           throws SQLException {

        MonitorEquipGetBO condBO = new MonitorEquipGetBO();
        condBO.setSotiId(sotiId);
        condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        // 監視装置情報検索
        MonitorEquipGetDAO getDAO = new MonitorEquipGetDAO(userId);
        List list = (List)getDAO.select(conn, condBO);

        MonitorEquipGetBO equipBO = null;
        if (!list.isEmpty()) {
            equipBO = (MonitorEquipGetBO)list.get(0);
        }

        // CWK2-0129 SI4 追加開始
        if (equipBO == null) {
            // エラーログ出力
            writeDBErrorLog(userId, "E_SOTI, E_SISNKAI, E_SISNJGSH, E_KIKIBILL, E_SOTIGN, E_STFOOR",
                            "A_SOTI_ID = " + sotiId);
        }
        // CWK2-0129 SI4 追加終了

        return equipBO;

    }


    /**
     * <p>[概 要] 指定された監視装置IDまたは情報転送装置IDから定間隔計測管理IDを取得して返します。</p>
     * <p>[詳 細] isSnmpがtrueの場合は監視装置ID、falseの場合は情報転送装置IDを検索条件にして、
     *            要求管理テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param equipId 監視装置IDまたは情報転送装置ID
     * @param isSnmp SNMP定間隔計測採取情報電文の処理かどうか
     * @return 定間隔計測管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getTeikanKid(DBConnection conn, String equipId, boolean isSnmp) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_TEIKAN_KID");                // 定間隔計測管理ID
        selClause.setDistinct(true);                    // 重複を省く

        WhereClause where = new WhereClause();
        if (isSnmp) {
            where.stringColumn("A_SOTI_ID").equal(equipId);   // 監視装置ID
        } else {
            where.stringColumn("A_XFER_ID").equal(equipId);   // 情報転送装置ID
        }
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);

        HintClause hint = new HintClause();
        hint.setAccessPath("INDEX_SS(E_REQUEST E_REQUEST_N2)");
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause,
                                               where, new OrderByClause(), hint).iterator();
        return it;
    }

    /**
     * <p>[概 要] 計測単位情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param keisokutaniCd 計測単位CD
     * @return 計測単位情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private MeasUnitBO getMeasUnitBO(DBConnection conn, int keisokutaniCd) throws SQLException {

        // 計測単位名称を取得
        SelectClause selClause = new SelectClause();
        selClause.column("A_KEISOKUTANI_NM");

        WhereClause where = new WhereClause();
        where.intColumn("A_KEISOKUTANI_CD").equal(keisokutaniCd);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_KEISOKU_TANI", selClause,
                                               where, new OrderByClause(), hint).iterator();

        String keisokutaniNm = null;
        if (it.hasNext()) {
            // 結果は1件のみ
            keisokutaniNm = (String)((HashMap)it.next()).get("A_KEISOKUTANI_NM");
        }

        MeasUnitBO unitBO = new MeasUnitBO();
        unitBO.setKeisokutaniCd(keisokutaniCd);
        unitBO.setKeisokutaniNm(keisokutaniNm);

        return unitBO;

    }

    /**
     * <p>[概 要] 計測内容情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param keisokuCd 計測内容CD
     * @return 計測内容情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private MeasContentsBO getMeasContentsBO(DBConnection conn, int keisokuCd) throws SQLException {

        // 計測内容名称を取得
        SelectClause selClause = new SelectClause();
        selClause.column("A_KEISOKU_NM");

        WhereClause where = new WhereClause();
        where.intColumn("A_KEISOKU_CD").equal(keisokuCd);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_KEISOKUNAIYO", selClause,
                                               where, new OrderByClause(), hint).iterator();

        String keisokuNm = null;
        if (it.hasNext()) {
            // 結果は1件のみ
            keisokuNm = (String)((HashMap)it.next()).get("A_KEISOKU_NM");
        }

        MeasContentsBO contentsBO = new MeasContentsBO();
        contentsBO.setKeisokuCd(keisokuCd);
        contentsBO.setKeisokuNm(keisokuNm);

        return contentsBO;

    }

    /**
     * <p>[概 要] 指定された条件のレコードが定間隔計測値テーブルに存在するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param keisokuCd 計測内容CD
     * @return 定間隔計測値テーブルに存在すればtrue、しなければfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExistRegIntMeasValue(DBConnection conn, String sotiId, int keisokuCd)
                                                                           throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);          // 監視装置ID
        where.intColumn("A_KEISOKU_CD").equal(keisokuCd);       // 計測内容CD

        HintClause hint = new HintClause();
        hint.setAccessPath("INDEX(E_TEIKAN E_TEIKAN_N2)");
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        int count = SimpleSQLExecuter.selectCount(conn, "E_TEIKAN", where, hint);

        return (count > 0);

    }

    /**
     * <p>[概 要] 定間隔計測値テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 定間隔計測採取情報共通項目
     * @param group 定間隔計測採取情報共通項目繰り返し部
     * @param equipBO 監視装置情報
     * @param unitBO 計測単位情報
     * @param contentsBO 計測内容情報
     * @param teikanKid 定間隔計測管理ID
     * @throws ParseException 採取時刻の解析に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateRegIntMeasValue(DBConnection conn, RegIntMeasExtrInfoCommonBO recvBO,
                                         RegIntMeasExtrInfoCommonGroup group, MonitorEquipGetBO equipBO,
                                         MeasUnitBO unitBO, MeasContentsBO contentsBO, long teikanKid)
                                         throws ParseException, SQLException {

        // レコード更新者
        String recUpdateId = getRecUpdateId(recvBO.getPersonalUserId());

        // 採取時刻を取得
        Timestamp clockInfo = convertClockInfo(recvBO.getClockInfo());

        UpdateClause updClause = new UpdateClause();

        // ※定間隔計測値IDは更新しない
        updClause.longColumn("A_TEIKAN_KID").setValue(teikanKid);
        updClause.stringColumn("A_BILL_ID").setValue(equipBO.getBillId());
        updClause.stringColumn("A_BILL_NM").setValue(equipBO.getBillNm());
        updClause.intColumn("A_FLOOR_CD").setValue(equipBO.getFloorCd());
        updClause.stringColumn("A_FLOOR_NM").setValue(equipBO.getFloorNm());
        updClause.stringColumn("A_SOTI_ID").setValue(equipBO.getSotiId());
        updClause.stringColumn("A_SOT_NM1").setValue(equipBO.getSotNm1());
        updClause.stringColumn("A_SOT_NM2").setValue(equipBO.getSotNm2());
        updClause.intColumn("A_GOKI").setValue(equipBO.getGoki());
        SimpleSQLExecuterUtil.setIntNull(updClause, "A_SOTIGN_CD", equipBO.getSotignCd());
        updClause.stringColumn("A_SOTIGN_NM").setValue(equipBO.getSotignNm());
        updClause.intColumn("A_SISNKAI_CD").setValue(equipBO.getSisnkaiCd());
        updClause.stringColumn("A_SISNKAI_NM").setValue(equipBO.getSisnkaiNm());
        updClause.intColumn("A_SISNJGSH_CD").setValue(equipBO.getSisnjgshCd());
        updClause.stringColumn("A_SISNJGSH_NM").setValue(equipBO.getSisnjgshNm());
        updClause.intColumn("A_KEISOKU_CD").setValue(contentsBO.getKeisokuCd());
        updClause.stringColumn("A_KEISOKU_NM").setValue(contentsBO.getKeisokuNm());
        updClause.intColumn("A_KEISOKUTANSISBT_CD").setValue(group.getKeisokutansisbtCd());
        updClause.intColumn("A_KEISOKUTANI_CD").setValue(unitBO.getKeisokutaniCd());
        updClause.stringColumn("A_KEISOKUTANI_NM").setValue(unitBO.getKeisokutaniNm());
        updClause.stringColumn("A_KYOKUSEI").setValue(group.getKyokusei());
        updClause.timestampColumn("A_TIME").setValue(clockInfo);
        // 計測値がNULLの場合はこの項目自体を更新しない
        if (group.getKeisoku() != null) {
            updClause.bigDecimalColumn("A_KEISOKU").setValue(group.getKeisoku());
        }
        // 計測値エラーコード
        updClause.intColumn("A_KEISOKU_ERR_CD").setValue
                      (getKeisokuErrCd(recvBO.getErrCd(), group.getKeisokuErrCd()));
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(equipBO.getSotiId());
        where.intColumn("A_KEISOKU_CD").equal(contentsBO.getKeisokuCd());

        HintClause hint = new HintClause();
        hint.setAccessPath("INDEX(E_TEIKAN E_TEIKAN_N2)");
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // ※ロックしない
        SimpleSQLExecuter.update(conn, "E_TEIKAN", updClause, where, hint, false);

    }

    /**
     * <p>[概 要] 定間隔計測値テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 定間隔計測採取情報共通項目
     * @param group 定間隔計測採取情報共通項目繰り返し部
     * @param equipBO 監視装置情報
     * @param unitBO 計測単位情報
     * @param contentsBO 計測内容情報
     * @param teikanKid 定間隔計測管理ID
     * @throws ParseException 採取時刻の解析に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertRegIntMeasValue(DBConnection conn, RegIntMeasExtrInfoCommonBO recvBO,
                                         RegIntMeasExtrInfoCommonGroup group, MonitorEquipGetBO equipBO,
                                         MeasUnitBO unitBO, MeasContentsBO contentsBO, long teikanKid)
                                         throws ParseException, SQLException {

        // レコード更新者
        String recUpdateId = getRecUpdateId(recvBO.getPersonalUserId());

        // 採取時刻を取得
        Timestamp clockInfo = convertClockInfo(recvBO.getClockInfo());

        InsertClause insClause = new InsertClause();

        // 定間隔計測値IDをシーケンスから取得
        long teikanId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIKAN_ID_SEQ");

        insClause.longColumn("A_TEIKAN_ID").setValue(teikanId);
        insClause.longColumn("A_TEIKAN_KID").setValue(teikanKid);
        insClause.stringColumn("A_BILL_ID").setValue(equipBO.getBillId());
        insClause.stringColumn("A_BILL_NM").setValue(equipBO.getBillNm());
        insClause.intColumn("A_FLOOR_CD").setValue(equipBO.getFloorCd());
        insClause.stringColumn("A_FLOOR_NM").setValue(equipBO.getFloorNm());
        insClause.stringColumn("A_SOTI_ID").setValue(equipBO.getSotiId());
        insClause.stringColumn("A_SOT_NM1").setValue(equipBO.getSotNm1());
        insClause.stringColumn("A_SOT_NM2").setValue(equipBO.getSotNm2());
        insClause.intColumn("A_GOKI").setValue(equipBO.getGoki());
        SimpleSQLExecuterUtil.setIntNull(insClause, "A_SOTIGN_CD", equipBO.getSotignCd());
        insClause.stringColumn("A_SOTIGN_NM").setValue(equipBO.getSotignNm());
        insClause.intColumn("A_SISNKAI_CD").setValue(equipBO.getSisnkaiCd());
        insClause.stringColumn("A_SISNKAI_NM").setValue(equipBO.getSisnkaiNm());
        insClause.intColumn("A_SISNJGSH_CD").setValue(equipBO.getSisnjgshCd());
        insClause.stringColumn("A_SISNJGSH_NM").setValue(equipBO.getSisnjgshNm());
        insClause.intColumn("A_KEISOKU_CD").setValue(contentsBO.getKeisokuCd());
        insClause.stringColumn("A_KEISOKU_NM").setValue(contentsBO.getKeisokuNm());
        insClause.intColumn("A_KEISOKUTANSISBT_CD").setValue(group.getKeisokutansisbtCd());
        insClause.intColumn("A_KEISOKUTANI_CD").setValue(unitBO.getKeisokutaniCd());
        insClause.stringColumn("A_KEISOKUTANI_NM").setValue(unitBO.getKeisokutaniNm());
        insClause.stringColumn("A_KYOKUSEI").setValue(group.getKyokusei());
        insClause.timestampColumn("A_TIME").setValue(clockInfo);
        insClause.bigDecimalColumn("A_KEISOKU").setValue(group.getKeisoku());
        // 計測値エラーコード
        insClause.intColumn("A_KEISOKU_ERR_CD").setValue
                      (getKeisokuErrCd(recvBO.getErrCd(), group.getKeisokuErrCd()));
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_TEIKAN", insClause, hint);

    }

    /**
     * <p>[概 要] 指定されたエラーコードから定間隔計測値テーブルに設定する計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errCd エラーコード
     * @param keisokuErrCd 計測値エラーコード
     * @return 定間隔計測値テーブルに設定する計測値エラーコード
     */
    private int getKeisokuErrCd(String errCd, int keisokuErrCd) {

        int code = NullValueConstants.INT_NULL;

        if (errCd.equals(ErrorCdConstants.NORMAL)) {
            // エラーコードが「正常」の場合
            // 計測値エラーコードをそのまま設定
            code = keisokuErrCd;

        } else if (errCd.equals(ErrorCdConstants.RE_COMM_ERROR) || errCd.equals(ErrorCdConstants.SOTI_COMM_ERROR)) {
            // エラーコードが「該当RE通信異常」または「該当装置通信異常」の場合
            // 「通信異常」を設定
            code = KeisokuErrCdConstants.COMMUNICATION_TROUBLE;

        } else if (errCd.equals(ErrorCdConstants.BIZ_RGLT)) {
            // エラーコードが「業務規制中」の場合
            // 「業務規制中」を設定
            code = KeisokuErrCdConstants.REGULATION_DURING;

        }

        return code;
    }

    /**
     * <p>[概 要] 採取時刻をTimestamp型に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clockInfo 採取時刻
     * @return 採取時刻
     * @throws ParseException 採取時刻の解析に失敗した場合
     */
    private Timestamp convertClockInfo(String clockInfo) throws ParseException {

        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
        return new Timestamp(df.parse(clockInfo).getTime());

    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 指定された個人ユーザIDがnullの場合は機能IDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param personalUserId 個人ユーザID
     * @return レコード更新者
     */
    private String getRecUpdateId(String personalUserId) {

        return (personalUserId == null ? RegIntMeasExtrConstants.FUNCTION_ID : personalUserId);
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBErrorLog(String userId, String table, String key) {
        // CWK2-0118FC2 修正行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_DB);
        logHelper.setMessageValues(new Object[]
            {table, key});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] リソース・ビジー時の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/02/15 故障管理ID:0001086 対応により追加。</p>
     * @param userId ユーザID
     */
    private void writeResourceBusyLog(String userId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(MESSAGE_ID_RESOURCE_BUSY);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 定間隔計測値レコードロック成否判定です。</p>
     * <p>[詳 細] 定間隔計測管理IDで定間隔計測値Enを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 SP 対応により追加。</p>
     * @param conn DBコネクション
     * @param teikanKid 定間隔計測管理ID
     * @param userId ユーザID
     * @return 取得結果が0件の場合はtrue
     * @throws SQLException DBアクセスエラー
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    // 故障管理ID:0001086 修正開始
    //private boolean isLockFail(DBConnection conn, long teikanKid, String userId) throws SQLException {
    private boolean isLockFail(DBConnection conn, long teikanKid, String userId)
    throws SQLException, EscapeBusinessComponentException {
    // 故障管理ID:0001086 修正終了
        int cnt = 0;
        RegIntMeasValLockBO lockBo = new RegIntMeasValLockBO();
        lockBo.setTeikanKid(teikanKid);
        // 故障管理ID:0001086 修正開始
        //cnt = new RegIntMeasValLockDAO(userId).select(conn, lockBo).size();
        try {
            cnt = new RegIntMeasValLockDAO(userId).select(conn, lockBo).size();
        } catch (SQLException se) {
            if (!DBLockCheckUtil.isCauseDbLock(se)) {
                throw se;
            }
            writeResourceBusyLog(userId);
            throw new EscapeBusinessComponentException();
        }
        // 故障管理ID:0001086 修正終了
        if (MHH.isDebug()) {
            MHH.debug("＊定間隔計測値取得数：" + cnt);
        }
        return cnt == 0;
    }

    /**
     * <p>[概 要] 要求管理取得判定です。</p>
     * <p>[詳 細] 定間隔計測管理IDを元に要求管理Enを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴]CWK2-0023 SP 対応により追加。</p>
     * @param conn DBコネクション
     * @param teikanKid 定間隔計測管理ID
     * @return 取得結果が0件の場合はtrue
     * @throws SQLException DBアクセスエラー
     */
    private boolean isNoTeikanKid(DBConnection conn, long teikanKid) throws SQLException {
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIKAN_KID").equal(teikanKid);    // 定間隔計測管理ID
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);    // 要求種別CD

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        int count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hint);
        if (MHH.isDebug()) {
            MHH.debug("＊要求管理取得数：" + count);
        }
        return count == 0;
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

}

/*
 * $Log: RegIntMeasExtrMeasAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
