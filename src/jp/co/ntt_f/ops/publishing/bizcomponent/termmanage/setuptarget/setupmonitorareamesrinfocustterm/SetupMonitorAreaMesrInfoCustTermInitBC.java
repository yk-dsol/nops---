package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWIII-0051SI 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)画面初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005 新規<br>
 *            2017/05/19 III-V1-5-1 変更
 *            2017/09/07 CWIII-0050SI 対応
 *            2017/09/22 CWIII-0051SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.8 $</p>
 * 
 * @author 木下 章子
 * @author 2017/05/19 飯島 健一 III-V1-5-1 変更
 * @author 2017/09/07 田頭 翼 CWIII-0050SI 修正
 * @author 2017/09/22 田頭 翼 CWIII-0051SI 修正
 */
public final class SetupMonitorAreaMesrInfoCustTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermInitBC.java,v 1.8 2017/08/23 04:56:50 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    // III-V1-5-1 修正行
    // private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MUSR_INFO_CUST_TERM_INIT_BC";
    private static final String FUNCTION_NAME = "監視区域設定(災対・情報表示・お客様監視)画面初期表示情報取得処理";

    /**
     * 東ＯＰＣありフラグです。
     */
    private boolean eastOpcFlag = false;

    /**
     * 西ＯＰＣありフラグです。
     */
    private boolean westOpcFlag = false;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMesrInfoCustTermInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaMesrInfoCustTermInitBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupMonitorAreaMesrInfoCustTermBO resMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        resMessage = (SetupMonitorAreaMesrInfoCustTermBO)req;

        try {
            if (MHH.isDebug()) {
                MHH.debug("初期処理：ＢＣ" + resMessage.toString());
            }

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }

            // CWIII-0051SI 修正開始
            //DBリンク名称を取得
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // III-V1-5-1 修正行
            //resMessage.setDbLinkNm(dscProxy.getEastAndWestDbLinkName());
            //resMessage.setDbLinkNm(dscProxy.getWestDbLinkName());
            resMessage.setDbLinkNm(conn.getDbLinkName());
            // CWIII-0051SI 修正終了

            // 全国端末の場合、全国のブロック支店情報を取得する
            if (resMessage.isAllAreasClientFlg()) {
                // ブロック支店情報(エリアコンボボックス)を取得処理
                SelectSetupMonitorAreaMesrInfoCustTermSitenAllDAO sitenDao
                     = new SelectSetupMonitorAreaMesrInfoCustTermSitenAllDAO(req.getPersonalUserId());
                // ブロック支店情報のセット
                resMessage.setAreaComboboxDetail((List)sitenDao.select(conn, resMessage));
            } else {
                // ブロック支店情報(エリアコンボボックス)を取得処理
                SelectSetupMonitorAreaMesrInfoCustTermSitenNmlDAO sitenDao
                     = new SelectSetupMonitorAreaMesrInfoCustTermSitenNmlDAO(req.getPersonalUserId());
                // ブロック支店情報のセット
                resMessage.setAreaComboboxDetail((List)sitenDao.select(conn, resMessage));
            }

            // ブロック支店が取得できない場合
            if (resMessage.getAreaComboboxDetail().isEmpty()) {
                // エラー電文
                resMessage.setDialogMessageId("CB17001");
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage("CB17001"));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();
            }

            // エリア～ビル設定情報取得
            SelectSetupMonitorAreaMesrInfoCustTermTsknDAO areaDao
                 = new SelectSetupMonitorAreaMesrInfoCustTermTsknDAO(req.getPersonalUserId());
            // エリア～ビル設定情報のセット
            resMessage.setDetail((List)areaDao.select(conn, resMessage));

            // 基本監視区域の東西OPC識別を取得する
            SelectSetupMonitorAreaMesrInfoCustTermOpcKbnDAO opcDao
            = new SelectSetupMonitorAreaMesrInfoCustTermOpcKbnDAO(req.getPersonalUserId());
            // 基本監視区域の東西OPC識別をセット
            List li = (List) opcDao.select(conn, resMessage);
            if (li != null) {
                if (!li.isEmpty()) {
                    resMessage.setOpcKbn(Integer.parseInt(li.get(0).toString()));
                }
            }

            // ビル資産と設備資産のどちらが選択されているかどうかを取得する
            SelectSetupMonitorAreaMesrInfoCustTermSiknSbtDAO sbtDao
            = new SelectSetupMonitorAreaMesrInfoCustTermSiknSbtDAO(req.getPersonalUserId());
            // 資産管理会社識別を取得
            li = (List) sbtDao.select(conn, resMessage);
            SetupMonitorAreaMesrInfoCustTermBO sisnBo = null;
            if (li != null) {
                if (!li.isEmpty()) {
                    sisnBo = (SetupMonitorAreaMesrInfoCustTermBO) li.get(0);
                    resMessage.setSisnkaiSbt(sisnBo.getSisnkaiSbt()); // 資産管理会社識別
                    resMessage.setSetteiCd(sisnBo.getSetteiCd()); // 設定状況CD
                }
            }

            //ビルVIEWのDBリンク名称を取得
            if (resMessage.getOpcKbn() == resMessage.getOpcSbtCd()) {
                //基本監視区域の東西OPC区分CDが自サーバの東西OPC区分と同一の場合、
                resMessage.setDbLinkNmKihon("");
            } else {
                //基本監視区域の東西OPC区分CDが自サーバの東西OPC区分と一致しない場合、
                // III-V1-5-1 修正行
                //resMessage.setDbLinkNmKihon("@" + dscProxy.getEastAndWestDbLinkName());
                resMessage.setDbLinkNmKihon("@" + conn.getDbLinkName());
            }

            // ビル詳細行を初期化する（登録からコールされたときを考慮）
            resMessage.setBildetail(null);

            // 資産管理会社情報を取得
            SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO bilDao =
                    new SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO(
                            req.getPersonalUserId());
            // 資産管理会社情報をセット
            resMessage.setBildetail((List) bilDao.select(conn, resMessage));


            // III-V1-5-1 削除開始
            // //通常時のビル(個別指定)設定情報を取得する
            // if (!PublishingUtil.isSvreOpretion()) {
            // III-V1-5-1 削除終了

            // 東西センタのどちらからデータを取得するかフラグを取得
            int referEastWestFlag =
                    getSelectEatherEntityFlag(conn, req.getPersonalUserId(), resMessage);
            if (referEastWestFlag != NullValueConstants.INT_NULL) {
                // 参照データが0件以外の場合

                // CWIII-0050SI 修正開始
                // 東西センタのどちらからデータを取得するかフラグを取得
                //resMessage.setReferEastWestFlag(getSelectEatherEntityFlag(
                //        conn, req.getPersonalUserId(), resMessage));
                resMessage.setReferEastWestFlag(referEastWestFlag);
                // CWIII-0050SI 修正終了
                
                SelectSetupMonitorAreaMesrInfoCustTermBilKoNmlDAO bilKoDao
                = new SelectSetupMonitorAreaMesrInfoCustTermBilKoNmlDAO(req.getPersonalUserId());
                // ビル(個別指定)設定情報をセット
                resMessage.setBilKodetail((List) bilKoDao.select(conn, resMessage));
            } else {
                // 参照データが0件の場合
                List emptyList = new ArrayList();
                resMessage.setBilKodetail(emptyList);
            }

            // III-V1-5-1 削除開始
            // } else {
            // //激甚時のビル(個別指定)設定情報を取得する
            // SelectSetupMonitorAreaMesrInfoCustTermBilKoGkjDAO bilKoDao
            // = new
            // SelectSetupMonitorAreaMesrInfoCustTermBilKoGkjDAO(req.getPersonalUserId());
            // //ビル(個別指定)設定情報をセット
            // resMessage.setBilKodetail((List)bilKoDao.select(conn, resMessage));
            //
            // }
            // III-V1-5-1 削除終了

            // 設備(資産管理会社指定)設定情報を取得する
            SelectSetupMonitorAreaMesrInfoCustTermEquipAllDAO equipKoDao
            = new SelectSetupMonitorAreaMesrInfoCustTermEquipAllDAO(req.getPersonalUserId());
            // 設備をセット
            resMessage.setEquipdetail((List)equipKoDao.select(conn, resMessage));

            //詳細が0件の場合、エラー
            if (resMessage.getEquipdetail().isEmpty()) {
                //エラー電文
                resMessage.setDialogMessageId("CB17001");
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage("CB17001"));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();
            }


            if (MHH.isDebug()) {
                MHH.debug("初期処理：応答電文" + resMessage.toString());
            }

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 東西どちらのスキーマを参照するかを判断するためのフラグを取得します。</p>
     * <p>[詳 細] ビル(個別指定)設定取得のDAOに使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param conn - コネクション
     * @param userId - ユーザＩＤ
     * @param bo - ビジネスオブジェクト
     * @return 東西スキーマ参照フラグ (0:両方のスキーマを参照、1:東スキーマのみ参照、2:西スキーマのみ参照)
     * @throws SQLException SQLエラー
     */
    public int getSelectEatherEntityFlag(DBConnection conn, String userId,
            SetupMonitorAreaMesrInfoCustTermBO bo) throws SQLException {

        // 東西参照フラグ
        int referEastWestFlag = NullValueConstants.INT_NULL;

        // ビル(個別指定)設定取得センタが東西どちらか取得する
        SelectSetupMonitorAreaMesrInfoCustTermKbtOpcKbnDAO kbtOpcKbnDAO =
                new SelectSetupMonitorAreaMesrInfoCustTermKbtOpcKbnDAO(userId);
        List opcSbtList = (List) kbtOpcKbnDAO.select(conn, bo);

        // ビル(個別指定)設定に東西のレコードが存在するかをチェックする
        for (int i = 0; i < opcSbtList.size(); i++) {
            SetupMonitorAreaMesrInfoCustTermBO opcSbtBo = (SetupMonitorAreaMesrInfoCustTermBO)opcSbtList.get(i);

            if (opcSbtBo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                eastOpcFlag = true; // 東OPCフラグ
            } else if (opcSbtBo.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
                westOpcFlag = true; // 西OPCフラグ
            }
        }

        // CWIII-0051SI 修正開始
        // III-V1-5-1 修正開始
        //if (eastOpcFlag && westOpcFlag) {    //東西両方のデータを参照する場合
        //    dblinkFlg = new Boolean(true);  //DBリンクフラグを立てる
        //    referEastWestFlag = 0;
        //} else if (eastOpcFlag && !westOpcFlag
        //        || !eastOpcFlag && westOpcFlag) {  //片側のみ参照する場合
        //
        //    // 自サーバのみ参照する場合
        //    if ((bo.getOpcSbtCd() == OpsSbtCdConstants.EAST && eastOpcFlag)
        //           || (bo.getOpcSbtCd() == OpsSbtCdConstants.WEST && westOpcFlag)) {
        //        referEastWestFlag = 1;  //フラグを「自センタ参照」にセットする
        //    } else {
        //        dblinkFlg = new Boolean(true);  //DBリンクフラグを立てる
        //        referEastWestFlag = 2;  //フラグを「対向センタ参照」にセットする
        //    }
        //
        //}
        // 東西どちらのスキーマを参照するのかを判定する
        //if (eastOpcFlag && westOpcFlag) {
        //    //DBリンクフラグを立てる
        //    dblinkFlg = new Boolean(true);
        //    // 東西両方のデータを参照する場合
        //    referEastWestFlag = 0;
        //} else if (eastOpcFlag) {
        //    // 東側のスキーマのみを参照する場合
        //    referEastWestFlag = 1;
        //} else if (westOpcFlag) {
        //    //DBリンクフラグを立てる
        //    dblinkFlg = new Boolean(true);
        //    // 西側のスキーマのみを参照する場合
        //    referEastWestFlag = 2;
        //}
        // III-V1-5-1 修正終了
        if (eastOpcFlag && westOpcFlag) {    //東西両方のデータを参照する場合
            dblinkFlg = new Boolean(true);  //DBリンクフラグを立てる
            referEastWestFlag = 0;
        } else if (eastOpcFlag && !westOpcFlag
                || !eastOpcFlag && westOpcFlag) {  //片側のみ参照する場合
        
            // 自サーバのみ参照する場合
            if ((bo.getOpcSbtCd() == OpsSbtCdConstants.EAST && eastOpcFlag)
                   || (bo.getOpcSbtCd() == OpsSbtCdConstants.WEST && westOpcFlag)) {
                referEastWestFlag = 1;  //フラグを「自センタ参照」にセットする
            } else {
                dblinkFlg = new Boolean(true);  //DBリンクフラグを立てる
                referEastWestFlag = 2;  //フラグを「対向センタ参照」にセットする
            }
        
        }
        // CWIII-0051SI 修正終了

        return referEastWestFlag;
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
 * $Log: SetupMonitorAreaMesrInfoCustTermInitBC.java,v $
 * Revision 1.8  2017/08/23 04:56:50  t.tagashira
 * SI故障一覧013対応
 *
 */
