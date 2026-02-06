package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//v3_2_16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoMonitorSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
//v3_2_16,35 追加終了
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditGroundAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] マクロ警報情報生成処理クラスです。</p>
 * <p>[詳 細] マクロ警報条件受信情報も基にＤＢを検索して、マクロ警報情報(警報情報(地気))を生成します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/09 CWK2-0043 PT2 対応。
 *            2008/01/16 v3_2-16,35 変更。</p>
 * <p>Copyright(c) 2005, 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/07/09 鈴木 加奈 CWK2-0043 PT2 バグ修正
 * @author 2008/01/16 李 哲換 v3_2-16,35 変更
 */
final class MacroAlarmInfoMakingBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmInfoMakingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マクロ警報条件受信情報をコンテキストにマッピングする際のキーです。
     */
    public static final String MACRO_KEIHJ_RECV_MSG_KEY =
        FunctionConstants.MACRO_ALARM_MAKING_ID + "_MACRO_KEIHJ_RECV_MSG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報情報生成処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MacroAlarmInfoMakingBC.class);

    /**
     * 警報ＩＤ採番用シーケンス名です。
     */
    private static final String KEIHO_ID_SEQ_NAME = "A_KEIHO_ID_SEQ";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MacroAlarmInfoMakingBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // ＤＢコネクション取得
            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

            // マクロ警報条件受信情報の取得
            MacroKeihjRecvBO macroKeihjRecvBO
                = (MacroKeihjRecvBO)context.get(MACRO_KEIHJ_RECV_MSG_KEY);

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報受信情報 macroKeihjRecvBO " + macroKeihjRecvBO);
            }
            // マクロ警報情報取得処理
            MacroKeihoGetDAO macroKeihoGetDAO = new MacroKeihoGetDAO(null);
            List lst = (List)macroKeihoGetDAO.select(conn, macroKeihjRecvBO);

            if (lst.isEmpty()) {
                // ログ出力
                String[] messageValue = new String[]{
                              "マクロ警報情報（マクロ警報,警報種別,警報内容,対応分類,監視装置,ブロック支店,"
                            + "県域支店,サービスセンタ,ビル,資産管理会社,資産管理事業所,設置フロア）"
                            , "マクロ警報ＩＤ = " + macroKeihjRecvBO.getMacroKeihoId()};
                writeNoDataLog(messageValue);
                return;
            }
            //v3_2-35 修正開始
            //GroundAlarmInfoBO groundAlarmInfoBO = (GroundAlarmInfoBO)lst.get(0);
            MacroKeihoGetBO macroKeihoGetBO = (MacroKeihoGetBO)lst.get(0);
            GroundAlarmInfoBO groundAlarmInfoBO = macroKeihoGetBO.getGroundAlarmInfoBO();
            //v3_2-35 修正終了

            if (MHH.isDebug()) {
                MHH.debug("警報情報（地気）取得結果 groundAlarmInfoBO " + groundAlarmInfoBO);
            }
            // 警報情報地気の設定
            groundAlarmInfoBO.setMsgKind(MsgKind.MACRO_KEIHO_KIND);         // 電文種別

            // 発生復旧フラグの判定、設定
            int heHuFlg = macroKeihjRecvBO.getHeHuFlg();
            if (heHuFlg == HeHuFlgConstants.GENERATING) {
                groundAlarmInfoBO.setHeHuFlg(HeHuFlg.GEN);                  // 発生復旧フラグ
            } else if (heHuFlg == HeHuFlgConstants.RESTORATION) {
                groundAlarmInfoBO.setHeHuFlg(HeHuFlg.REST);                 // 発生復旧フラグ
            }
            groundAlarmInfoBO.setKeihoSibtCd(KeihoSibtCd.MACRO);                    // 警報識別ＣＤ
            groundAlarmInfoBO.setKeihoSistCd(KeihoSistCd.NON_SETUP);                // 警報識別詳細ＣＤ
            groundAlarmInfoBO.setKeihodtSbt(macroKeihjRecvBO.getKeihodtSbt());      // 警報日時識別
            // CWK2-0043 PT2 削除開始
//            groundAlarmInfoBO.setCenterDivId(macroKeihjRecvBO.getCenterDivId());    // センタ接続装置ＩＤ
//            groundAlarmInfoBO.setXferId(macroKeihjRecvBO.getXferId());              // 情報転送装置ＩＤ
            // CWK2-0043 PT2 削除終了
            groundAlarmInfoBO.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);            // 地気端子種別ＣＤ（一般）

            // v3_2-16 追加開始
            //自動対応管理フラグを取得し、警報電文に設定する。

            if (groundAlarmInfoBO.getHeHuFlg().isRest()) {
                // 自動対応管理フラグ０（自動発行対象外）を設定
                groundAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            } else {

                // 対応自動発行条件要否検索のパラメータ用BO
                SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

                //警報種別CD
                supportAutoIssueSelectInputBO.setKeihousbtCdw(groundAlarmInfoBO.getKeihouSbtCd().getValue());
                //警報識別CD
                supportAutoIssueSelectInputBO.setKeihoSibtCdw(groundAlarmInfoBO.getKeihoSibtCd().getValue());
                //警報識別詳細CD(DAO共通のために固定値「０」を設定しました。)
                supportAutoIssueSelectInputBO.setKeihoSistCdw(KeihoSistCd.NON_SETUP.getValue());

                // 対応自動発行条件要否検索処理
                SupportAutoIssueSelectDAO supportAutoIssueSelectDAO = new SupportAutoIssueSelectDAO(null);

                List dbSupportAutoIssueSelectList;

                // 対応自動発行条件要否検索クラスの実行
                dbSupportAutoIssueSelectList = (List)supportAutoIssueSelectDAO
                    .select(conn, supportAutoIssueSelectInputBO);

                if (((Integer)dbSupportAutoIssueSelectList.get(0)).intValue() > 0) {
                    // 自動対応管理フラグ１（自動発行対象）を設定
                    groundAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                } else {
                    // 自動対応管理フラグ０（自動発行対象外）を設定
                    groundAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                }
            }

            // v3_2-16 追加終了

            // v3_2-35 追加開始
            /*
             * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。
             */
            // 対応分類情報検索のパラメータ用BO
            SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
            //監視装置ID
            supportInfoSelectInputBO.setSotiId(groundAlarmInfoBO.getSotiId().getValue());
            //資産管理会社CD(ビル)
            supportInfoSelectInputBO.setSisnkaiBillCd(macroKeihoGetBO.getSisnkaiBillCd());
            //資産管理会社CD(装置)
            supportInfoSelectInputBO.setSisnkaiSotCdw(groundAlarmInfoBO.getSisnkaiSoCd().getValue());
            //ビルID
            supportInfoSelectInputBO.setBillIdw(groundAlarmInfoBO.getBillId().getValue());
            //警報種別CD
            supportInfoSelectInputBO.setKeihousbtCdw(groundAlarmInfoBO.getKeihouSbtCd().getValue());
            //警報内容CD
            supportInfoSelectInputBO.setKeihouCdw(groundAlarmInfoBO.getKeihouCd().getValue());
            //警報識別CD
            supportInfoSelectInputBO.setKeihoSibtCdw(groundAlarmInfoBO.getKeihoSibtCd().getValue());
            //警報識別詳細CD
            supportInfoSelectInputBO.setKeihoSistCdw(groundAlarmInfoBO.getKeihoSistCd().getValue());

            // 対応分類情報検索処理
            SupportInfoMonitorSelectDAO supportInfoMonitorSelectDAO = new SupportInfoMonitorSelectDAO(null);

            List dbSupportInfoMonitorSelectList;

            // 対応分類情報検索クラスの実行
            dbSupportInfoMonitorSelectList = (List)supportInfoMonitorSelectDAO.select(conn,
                    supportInfoSelectInputBO);

            SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                   dbSupportInfoMonitorSelectList.get(0);

            //対応分類ＣＤ
            groundAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
            //対応分類名称
            groundAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

            // v3_2-35 追加終了

            EditGroundAlarmInfoBO editGroundAlarmInfoBO = new EditGroundAlarmInfoBO();
            editGroundAlarmInfoBO.setAlarmInfoGroup(groundAlarmInfoBO);             // 警報情報（地気）

            editGroundAlarmInfoBO.setHanteiHeHuFlg(heHuFlg);                        // 判定後発生復旧フラグ

            // 警報ＩＤの採番
            long lngKeihoId;

            lngKeihoId = OracleSequenceGenerator.nextLongValue(conn, KEIHO_ID_SEQ_NAME);
            if (MHH.isDebug()) {
                MHH.debug("警報ＩＤを採番=" + lngKeihoId);
            }
            editGroundAlarmInfoBO.setKeihoId(lngKeihoId);                           // 警報ＩＤ

            editGroundAlarmInfoBO.setHAKeihoId(macroKeihjRecvBO.getKeihoId());      // 発生警報ＩＤ
            editGroundAlarmInfoBO.setTourokuMdt(macroKeihjRecvBO.getTourokuMdt());  // 登録日時
            editGroundAlarmInfoBO.setKeisokuGid(macroKeihjRecvBO.getKeisokuGid());  // 警報計測値グループＩＤ
            editGroundAlarmInfoBO.setRecUpdateId(FunctionConstants.MACRO_ALARM_MAKING_ID); // 機能ＩＤ
            editGroundAlarmInfoBO.setTushincFlg(TushinCFlgConstants.NORMAL);        // 通信異常マスク中フラグ
            editGroundAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);    // 対応中フラグ（対応前）
            editGroundAlarmInfoBO.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);   // 配信対象区分（未確認）

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // 警報一覧に生成されたマクロ警報情報を追加する
            editAlarmInfoList.add(editGroundAlarmInfoBO);

            if (MHH.isDebug()) {
                MHH.debug("編集用警報情報（地気）取得結果 editGroundAlarmInfoBO " + editGroundAlarmInfoBO);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

}

/*
 * $Log: MacroAlarmInfoMakingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
