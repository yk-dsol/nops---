package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//v3_2-16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoCenterSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
//v3_2-16,35 追加終了
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.message.eis.node.group.SubstrtTrblAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgbuCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjghbCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshRid;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiRid;
import jp.co.ntt_f.ops.message.eis.node.items.SitenCd;
import jp.co.ntt_f.ops.message.eis.node.items.SitenRid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報情報（基板異常）生成クラスです。</p>
 * <p>[詳 細] 基盤異常情報編集処理を実行するためのクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/08 v3_2-16,35 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2008/01/08 李 哲換 v3_2-16,35 変更
 */
final class SubstrtTrblAlarmInfoBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$ID$";

    /**
     * 地気情報をコンテキストにマッピングする際のキーです。
     */
    public static final String SUBSTRT_MSG_KEY = "SUBSTRT_MSG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "基盤異常情報編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SubstrtTrblAlarmInfoBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SubstrtTrblAlarmInfoBC(BusinessComponentContext context) {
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

        try {
            // コネクションの取得を行います。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // センタ接続装置検索用のBOを作成します。
            SubstrtTrblEquipSelectBO equipBO =
                (SubstrtTrblEquipSelectBO)context.get(SubstrtTrblEquipSelectBO.MESSAGE_KEY);
            // センタ接続装置情報の検索処理を行います。
            SubstrtTrblEquipSelectDAO substrtTrblEquipSelectDAO = new SubstrtTrblEquipSelectDAO(null);
            MHH.debug("SubstrtTrblEquipSelectDAO 起動：");
            List equipLst = (List)substrtTrblEquipSelectDAO.select(conn, equipBO);

            if (equipLst.size() < 1) {
                // 対象となるセンタ接続装置情報が存在しない場合、ログを出力します。
                String[] messageValue = new String[]{
                              "センタ接続装置情報"
                            , ",センタ接続装置ＩＤ = " + equipBO.getCenterDivId()};
                writeNoDataLog(messageValue);
                return;
            }

            // センタ接続装置情報を格納します。
            SubstrtTrblEquipSelectBO rowEquip = (SubstrtTrblEquipSelectBO)equipLst.get(0);
            if (MHH.isDebug()) {
                MHH.debug("SubstrtTrblEquipSelectBO rowEquip >>> \n" + rowEquip.toString());
            }

            // 基板異常情報検索用のBOを作成作成します。
            SubstrtTrblSelectBO selectBO = (SubstrtTrblSelectBO)context.get(SubstrtTrblSelectBO.MESSAGE_KEY);

            // 基板異常情報の検索処理を行います。
            SubstrtTrblSelectDAO substrtTrblSelectDAO = new SubstrtTrblSelectDAO(null);
            MHH.debug("SubstrtTrblEquipSelectDAO 起動：");
            List selectLst = (List)substrtTrblSelectDAO.select(conn, selectBO);
            if (selectLst.size() < 1) {
                // 対象となる基盤異常情報が存在しない場合、ログを出力します。
                String[] messageValue = new String[]{
                              "基板異常情報"
                            , ",基板異常ＣＤ = " + selectBO.getKibanCd()};
                writeNoDataLog(messageValue);
                return;
            }

            // 基板異常情報を格納します。
            SubstrtTrblSelectBO rowSubstrt = (SubstrtTrblSelectBO)selectLst.get(0);
            if (MHH.isDebug()) {
                MHH.debug("SubstrtTrblSelectBO rowSubstrt >>> \n" + rowSubstrt.toString());
            }

            // センタ接続装置情報と基板異常情報から警報情報（基板異常）を作成します。
            // v3_2-16,35 修正開始
            //context.put(SUBSTRT_MSG_KEY, setAlarmInfo(equipBO,
            //                                          rowEquip,
            //                                          rowSubstrt));
            context.put(SUBSTRT_MSG_KEY, setAlarmInfo(equipBO,
                    rowEquip,
                    rowSubstrt,
                    conn));
            // v3_2-16,35 修正終了
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 警報情報（基板異常）を返します。</p>
     * <p>[詳 細] センタ接続装置取得情報、基板異常取得情報を基に警報情報（基板異常）を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/08 李 哲換 v3_2-16,35 対応。</p>
     * @param selectBo      センタ接続装置検索情報
     * @param equipBo       センタ接続装置取得情報
     * @param substrtBo     基板異常取得情報
     * @param conn          コネクション
     * @return 警報情報（基板異常）
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    //private SubstrtTrblAlarmInfoBO setAlarmInfo(
    //                    SubstrtTrblEquipSelectBO selectBo,
    //                    SubstrtTrblEquipSelectBO equipBo,
    //                    SubstrtTrblSelectBO substrtBo) {
    private SubstrtTrblAlarmInfoBO setAlarmInfo(
            SubstrtTrblEquipSelectBO selectBo,
            SubstrtTrblEquipSelectBO equipBo,
            SubstrtTrblSelectBO substrtBo,
            DBConnection conn) throws BusinessComponentException {
        SubstrtTrblAlarmInfoBO alarmBo = new SubstrtTrblAlarmInfoBO();

        // 検索情報より警報電文に設定します。
        alarmBo.setMsgKind(selectBo.getMsgKind());                               // 電文種別を設定します。
        alarmBo.setHeHuFlg(selectBo.getHeHuFlg());                               // 発生・復旧フラグを設定します。
        // 警報情報の設定を行います。
        alarmBo.setKeihouCd(new KeihouCd(substrtBo.getKibanCd()));               // 警報内容ＣＤを設定します。
        alarmBo.setKeihouNm(new KeihouNm(substrtBo.getKibanNm()));               // 警報内容名称を設定します。
        alarmBo.setKeihouSbtCd(new KeihouSbtCd(substrtBo.getKeihousbtCd()));     // 警報種別ＣＤを設定します。
        alarmBo.setKeihouSbtNm(new KeihouSbtNm(substrtBo.getKeihousbtNm()));     // 警報種別名称を設定します。
        alarmBo.setKeihodtSbt(selectBo.getKeihodtSbt());                         // 警報日時種別を設定します。
        alarmBo.setKeihoSibtCd(new KeihoSibtCd(substrtBo.getKeihoSibtCd()));     // 警報識別ＣＤを設定します。
        alarmBo.setKeihoSistCd(new KeihoSistCd(substrtBo.getKeihoSistCd()));     // 警報識別詳細ＣＤを設定します。
        alarmBo.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);                       // 地気端子種別ＣＤを設定します。
        // v3_2-35 削除開始
        //alarmBo.setTaioubunruiCd(new TaioubunruiCd(equipBo.getTaioubunruiCd())); // 対応分類ＣＤを設定します。
        //alarmBo.setTaioubunruiNm(new TaioubunruiNm(equipBo.getTaioubunruiNm())); // 対応分類名称を設定します。
        // v3_2-35 削除終了
        alarmBo.setTidenMskFlg(new TidenMskFlg(substrtBo.getTidenmskFlg()));     // 停電マスクフラグを設定します。
        alarmBo.setKeihoMskFlg(new KeihoMskFlg(substrtBo.getKeihoMskFlg()));     // 警報マスクフラグを設定します。
        alarmBo.setAutoDevFlg(AutoDevFlg.NONTARGET);                              // 自動配信対象フラグを設定します。
        // v3_2-16 削除行
        //alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);                       // 自動対応管理フラグを設定します。
        alarmBo.setMbFlg(MbFlg.MKEI);                                            // Ｍ系・簡易ＲＥ識別フラグを設定します。
        // ＲＥ情報の設定を行います。
        alarmBo.setProcResult(selectBo.getProcResult());                         // 処理結果を設定します。
        alarmBo.setErrCd(selectBo.getErrCd());                                   // エラーコードを設定します。
        alarmBo.setCenterDivId(selectBo.getCenterDivId());                       // センタ接続装置ＩＤを設定します。
        // ビル情報の設定を行います。
        alarmBo.setBillId(new BillId(equipBo.getBillId()));                      // ビルＩＤを設定します。
        alarmBo.setBillRid(new BillRid(equipBo.getBillRid()));                   // ビル履歴ＩＤを設定します。
        alarmBo.setBlrankCd(new BlrankCd(equipBo.getBlrankCd()));                // ビルランクＣＤを設定します。
        alarmBo.setSisnkaiBkRid(new SisnkaiRid(equipBo.getSisnkaiBkRid()));      // 資産管理会社履歴(ビル)を設定します。
        // 監視装置情報の設定を行います。
        alarmBo.setSotiId(new SotiId(equipBo.getSotiId()));                     // 監視装置ＩＤを設定します。
        alarmBo.setKsouchiRid(new KsouchiRid(equipBo.getKsouchiRid()));         // 監視装置履歴ＩＤを設定します。
        alarmBo.setSitenCd(new SitenCd(equipBo.getSitenCd()));                  // ブロック支店ＣＤを設定します。
        alarmBo.setSitenRid(new SitenRid(equipBo.getSitenRid()));               // ブロック支店履歴ＩＤを設定します。
        alarmBo.setEigyoCd(new EigyoCd(equipBo.getEigyoCd()));                  // 県域支店ＣＤを設定します。
        alarmBo.setEigyoRid(new EigyoRid(equipBo.getEigyoRid()));               // 県域支店履歴ＩＤを設定します。
        alarmBo.setScCd(new ScCd(equipBo.getScCd()));                           // サービスセンタＣＤを設定します。
        alarmBo.setScRid(new ScRid(equipBo.getScRid()));                        // サービスセンタ履歴ＩＤを設定します。
        alarmBo.setFloorCd(new FloorCd(equipBo.getFloorCd()));                  // 設置フロアＣＤを設定します。
        alarmBo.setFloorNm(new FloorNm(equipBo.getFloorNm()));                  // 設置フロア名称を設定します。
        alarmBo.setSisnkaiSoCd(new SisnkaiCd(equipBo.getSisnkaiCd()));          // 資産管理会社ＣＤ（センタ接続装置）を設定します。
        alarmBo.setSisnkaiSoRid(new SisnkaiRid(equipBo.getSisnkaiRid()));       // 資産管理会社履歴ＩＤ（センタ接続装置）を設定します。
        alarmBo.setSisnjghbCd(new SisnjghbCd(equipBo.getSisnjghbCd()));         // 資産管理事業本部ＣＤを設定します。
        alarmBo.setSisnjgbuCd(new SisnjgbuCd(equipBo.getSisnjgbuCd()));         // 資産管理事業部ＣＤを設定します。
        alarmBo.setSisnjgshCd(new SisnjgshCd(equipBo.getSisnjgshCd()));         // 資産管理事業所ＣＤを設定します。
        alarmBo.setSisnjgshRid(new SisnjgshRid(equipBo.getSisnjgshRid()));      // 資産管理事業所履歴ＩＤを設定します。
        alarmBo.setSinsetuFlg(SinsetuFlg.NOT_EXIST);                            // 新設中試験モードフラグを設定します。

        // v3_2-16 追加開始
        //自動対応管理フラグを取得し、警報電文に設定する。

        if (KeihodtSbt.INIT.equals(alarmBo.getKeihodtSbt()) && alarmBo.getHeHuFlg().isRest()) {
            // 自動対応管理フラグ０（自動発行対象外）を設定
            alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
        } else {

            // 対応自動発行条件要否検索のパラメータ用BO
            SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

            //警報種別CD
            supportAutoIssueSelectInputBO.setKeihousbtCdw(substrtBo.getKeihousbtCd());
            //警報識別CD
            supportAutoIssueSelectInputBO.setKeihoSibtCdw(substrtBo.getKeihoSibtCd());
            //警報識別詳細CD
            supportAutoIssueSelectInputBO.setKeihoSistCdw(substrtBo.getKeihoSistCd());

            // 対応自動発行条件要否検索処理
            SupportAutoIssueSelectDAO supportAutoIssueSelectDAO = new SupportAutoIssueSelectDAO(null);

            List dbSupportAutoIssueSelectList;

            try {
                // 対応自動発行条件要否検索クラスの実行
                dbSupportAutoIssueSelectList = (List)supportAutoIssueSelectDAO
                    .select(conn, supportAutoIssueSelectInputBO);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            if (((Integer)dbSupportAutoIssueSelectList.get(0)).intValue() > 0) {
                // 自動対応管理フラグ１（自動発行対象）を設定
                alarmBo.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
            } else {
                // 自動対応管理フラグ０（自動発行対象外）を設定
                alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            }
        }

        // v3_2-16 追加終了

        // v3_2-35 追加開始
        /*
         * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。
         */
        // 対応分類情報検索のパラメータ用BO
        SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
        //センタ接続装置ＩＤ
        supportInfoSelectInputBO.setCenterDivId(equipBo.getSotiId());
        //監視装置ID
        supportInfoSelectInputBO.setSotiId(equipBo.getSotiId());
        //資産管理会社CD(ビル)
        supportInfoSelectInputBO.setSisnkaiBillCd(equipBo.getSisnkaiBillCd());
        //資産管理会社CD(装置)
        supportInfoSelectInputBO.setSisnkaiSotCdw(equipBo.getSisnkaiCd());
        //ビルID
        supportInfoSelectInputBO.setBillIdw(equipBo.getBillId());
        //警報種別CD
        supportInfoSelectInputBO.setKeihousbtCdw(substrtBo.getKeihousbtCd());
        //警報内容CD
        supportInfoSelectInputBO.setKeihouCdw(substrtBo.getKibanCd());
        //警報識別CD
        supportInfoSelectInputBO.setKeihoSibtCdw(substrtBo.getKeihoSibtCd());
        //警報識別詳細CD
        supportInfoSelectInputBO.setKeihoSistCdw(substrtBo.getKeihoSistCd());

        // 対応分類情報検索処理
        SupportInfoCenterSelectDAO supportInfoCenterSelectDAO = new SupportInfoCenterSelectDAO(null);

        List dbSupportInfoCenterSelectList;

        try {
            // 対応分類情報検索クラスの実行
            dbSupportInfoCenterSelectList = (List)supportInfoCenterSelectDAO.select(conn, supportInfoSelectInputBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
            dbSupportInfoCenterSelectList.get(0);

        //対応分類ＣＤ
        alarmBo.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
        //対応分類名称
        alarmBo.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

        // v3_2-35 追加終了
        if (MHH.isDebug()) {
            MHH.debug("alarmBo 警報電文 \n" + alarmBo.toString());
        }

        return alarmBo;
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
 * $Log: SubstrtTrblAlarmInfoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
