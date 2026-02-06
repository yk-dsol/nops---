package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RecvElecTypeConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.SelectBillDetailDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;

/**
 * <p>[概 要] 停電管理機能処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/1/24 v2_2-18 新規</p>
 * <p>[履 歴] 2007/2/27 CW22-0052SI 修正</p>
 * <p>[履 歴] 2008/01/21 v3_2-365 変更</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/24 大久保彰 初版
 * @author 2007/2/27 大久保彰 CW22-0052SI 修正
 * @author 2007/3/7  大久保彰 CW22-0137SI 修正
 * @author 2008/01/21 李 哲換 v3_2-365 変更
 */
public final class PowerfailManageBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電管理機能処理";

    /**
     * 更新情報を設定したリストを受け渡すためのキーです。
     */
    public static final String POWER_ALARM_LIST_KEY = "POWER_ALARM_LIST_KEY";

    /**
     * 不正電文受信時のメッセージ ID です。
     */
    public static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 固定定数0 です。
     */
    public static final int ZERO = 0;

    /**
     * 固定定数1 です。
     */
    public static final int ONE = 1;

    // CW22-0052SI 追加 開始
    /**
     * 初回停電発生を表す処理区分 です。
     */
    public static final int SYOKAI_GEN = 0;

    /**
     * 停電発生(停電管理中)を表す処理区分 です。
     */
    public static final int NOTSYO_GEN = 1;

    /**
     * 停電復旧を表す処理区分 です。
     */
    public static final int FUK_RES = 2;

    /**
     * 停電復旧(停電管理なし)を表す処理区分 です。
     */
    public static final int NOTHAT_RES = 3;
    // CW22-0052SI 追加 終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(PowerfailManageBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailManageBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 配信SVに渡すビル停電管理電文リスト
        List sendList = new ArrayList();

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        // ＤＢコネクション取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();
        // 警報数を取得
        int intEditAlarmCount = editAlarmInfoList.size();
        // 業拡装置フラグ
        int gyoSotiFlg = NullValueConstants.INT_NULL;
        // 装置資産管理会社CD
        int sisnSoti = NullValueConstants.INT_NULL;
        // 業拡装置有無フラグ
        int gyoBillFlg = NullValueConstants.INT_NULL;

        // 東西OPC識別CD
        int ewopccd = 0;
        ewopccd = editMsgAlarmInfoBO.getOpcSbtCd();

        if (MHH.isDebug()) {
            MHH.debug("編集用警報情報：" + editMsgAlarmInfoBO);
            MHH.debug("DBコネクション：" + conn);
            MHH.debug("警報一覧：" + intEditAlarmCount);
            MHH.debug("東西OPC識別：" + ewopccd);
        }

        // CW22-0052SI 追加 開始
        try {
        // CW22-0052SI 追加 終了

            // 以下、警報数分だけ繰り返す
            for (int i = 0; i < intEditAlarmCount; i++) {

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);
                // 警報情報を取得
                AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();
                // 警報種別ＣＤ確認用
                KeihouSbtCd keihouSbtCd = editAlarmInfoGroup.getAlarmInfoGroup().getKeihouSbtCd(); // 警報種別ＣＤ

                // CW22-0052SI 追加 開始
                // 停電以外は次警報を確認
                if (!(keihouSbtCd.isPowerfail())) {
                    continue;
                }
                // CW22-0052SI 追加 終了

                if (MHH.isDebug()) {
                    MHH.debug("取得電文：停電です");
                    MHH.debug("警報数：" + intEditAlarmCount);
                    MHH.debug("現在回転数：" + i);
                    MHH.debug("警報情報：" + alarmInfoGroup);
                    MHH.debug("警報種別：" + keihouSbtCd);
                }

                // CW22-0052SI 移動 開始
                // 停電電文
                PowerfailBO powerfailBO = new PowerfailBO();
                // CW22-0052SI 移動 終了

                // 業拡フラグ取得
                // 監視装置IDを取得
                String sotiId = editAlarmInfoGroup.getAlarmInfoGroup().getSotiId().getValue();
                // ビルIDを取得
                String bilId = editAlarmInfoGroup.getAlarmInfoGroup().getBillId().getValue();

                if (MHH.isDebug()) {
                    MHH.debug("装置ID取得：" + sotiId);
                    MHH.debug("ビルID取得：" + bilId);
                }

                //業拡装置フラグを取得します
                gyoSotiFlg = NullValueConstants.INT_NULL;
                sisnSoti = NullValueConstants.INT_NULL;

                sisnSoti = alarmInfoGroup.getSisnkaiSoCd().getValue();
                gyoSotiFlg = getGykFlg(conn, sisnSoti);

                if (MHH.isDebug()) {
                    MHH.debug("業拡装置フラグ取得：" + gyoSotiFlg);
                }

                //業拡装置有無フラグ取得
                gyoBillFlg = NullValueConstants.INT_NULL;
                gyoBillFlg = getgyokakuFlg(conn, bilId);

                if (MHH.isDebug()) {
                    MHH.debug("電文ビルID：" + bilId);
                    MHH.debug("業拡装置有無フラグ：" + gyoBillFlg);
                }

                //設備Ｉ/Ｆ取得
                int sotiIf = getsotiIf(conn, sotiId);

                if (MHH.isDebug()) {
                    MHH.debug("電文装置ID：" + sotiId);
                    MHH.debug("設備Ｉ/Ｆ取得：" + sotiIf);
                }

                // 受電形態名称取得
                String recvelecNm = null;
                // CW22-0052SI 移動 開始
                //判定後発生・復旧フラグ取得
                //int hehu = editAlarmInfoGroup.getHanteiHeHuFlg();
                // CW22-0052SI 移動 終了
                int recvelec = 0;

                // CW22-0052SI 変更 開始
                //String koBill = getKOBill(conn, bilId);
                //if (koBill == null) {
                if (isRecvelecJudge(conn, bilId)) {
                // CW22-0052SI 変更 終了
                    // 商用受電
                    recvelec   = RecvElecTypeConstants.BUSINES_RECVELEC;
                    // CW22-0052SI 変更 開始
                    //recvelecNm = MultipurpCodeManager.getMultipurpCode(conn, "001022",
                    //        "0", MultipurpCodeManager.CODE_PROP_NM);
                    recvelecNm = MultipurpCodeManager.getMultipurpCode(conn,
                            MultipurpCodeManager.RECEIVED_TYPE,
                            "0", MultipurpCodeManager.CODE_PROP1);
                    // CW22-0052SI 変更 終了
                    if (MHH.isDebug()) {
                        MHH.debug("受電形態：" + recvelecNm);
                    }
                } else {
                    // 二次受電
                    recvelec   = RecvElecTypeConstants.SECOND_RECVELEC;
                    // CW22-0052SI 変更 開始
                    //recvelecNm = MultipurpCodeManager.getMultipurpCode(conn, "001022",
                    //        "1", MultipurpCodeManager.CODE_PROP_NM);
                    recvelecNm = MultipurpCodeManager.getMultipurpCode(conn,
                            MultipurpCodeManager.RECEIVED_TYPE,
                            "1", MultipurpCodeManager.CODE_PROP1);
                    // CW22-0052SI 変更 終了
                    if (MHH.isDebug()) {
                        MHH.debug("受電形態：" + recvelecNm);
                    }
                }

                //編集用出力停電情報
                // CW22-0052SI 削除 開始
                //PowerfailBO itemGetBO = new PowerfailBO();
                // CW22-0052SI 削除 終了
                PowerfailDetailBO itemGetDtBO = new PowerfailDetailBO();

                //取得した項目の挿入
                // CW22-0052SI 変更 開始
                //itemGetBO.setReceivedType(recvelec);
                //itemGetBO.setReceivedTypeNm(recvelecNm);
                //itemGetBO.setGyokakuFlg(gyoBillFlg);
                powerfailBO.setReceivedType(recvelec);
                powerfailBO.setReceivedTypeNm(recvelecNm);
                powerfailBO.setGyokakuFlg(gyoBillFlg);
                // CW22-0052SI 変更 終了
                itemGetDtBO.setGyksotiFlg(gyoSotiFlg);
                itemGetDtBO.setSotiIfCd(sotiIf);

                // CW22-0052SI 移動 開始
                // 電文共通項目検索初期処理
                AlarmBO comparam = new AlarmBO();
                List comresult = new ArrayList();
                // 警報電文共通項目検索に必要な値をセットします。
                comparam.setBillRk(MultipurpCodeManager.BILL_RANK);
                comparam.setBillId(bilId);
                if (MHH.isDebug()) {
                    MHH.debug("ビルランク取得：" + comparam.getBillRk());
                }
                // 共通電文項目情報を検索
                SelectBillDetailDAO comDetail = new SelectBillDetailDAO();
                comresult = (ArrayList)comDetail.select(conn, comparam);
                if (MHH.isDebug()) {
                    MHH.debug("共通電文項目取得：" + comresult);
                }
                //共通電文項目BO
                AlarmBO alarmBO = new AlarmBO();
                //共通電文項目の受け取り
                Iterator iterator = comresult.iterator();
                if (iterator.hasNext()) {
                    alarmBO = (AlarmBO)iterator.next();
                }
                // CW22-0052SI 移動 終了

                // CW22-0052SI 移動 開始
                //電文種別
                powerfailBO.setMessageKind(MessageKindConstants.POWERFAIL_ALARM);
                //ブロック支店ＣＤ
                powerfailBO.setSitenCd(alarmInfoGroup.getSitenCd().getValue());
                //ブロック支店名称
                powerfailBO.setSitenNm(alarmBO.getSitenNm());
                //県域支店ＣＤ
                powerfailBO.setEigyoCd(alarmInfoGroup.getEigyoCd().getValue());
                //県域支店名称
                powerfailBO.setEigyoNm(alarmBO.getEigyoNm());
                //サービスセンタＣＤ
                powerfailBO.setScCd(alarmInfoGroup.getScCd().getValue());
                //サービスセンタ
                powerfailBO.setScNm(alarmBO.getScNm());
                //ビルＩＤ
                powerfailBO.setBillId(alarmInfoGroup.getBillId().getValue());
                //ビル名称
                powerfailBO.setBillNm(alarmBO.getBillNm());
                //ビル読み仮名
                powerfailBO.setBillKnm(alarmBO.getBillKnm());
                //ビルランクＣＤ
                powerfailBO.setBlrankCd(alarmInfoGroup.getBlrankCd().getValue());
                //ビルランク
                powerfailBO.setBillRk(alarmBO.getBillRk());
                //資産管理会社ＣＤ（ビル）
                powerfailBO.setKSisnkaiCd(alarmBO.getKSisnkaiCd());
                //資産管理会社名称（ビル）
                powerfailBO.setKSisnkaiNm(alarmBO.getKSisnkaiNm());
                //特定作業中フラグ
                powerfailBO.setTokuteiOnFlg(alarmBO.getTokuteiOnFlg());
                //東西ＯＰＣコード
                powerfailBO.setOpcSbtCd(ewopccd);
                // CW22-0052SI 移動 終了

                // CW22-0052SI 移動 開始
                int hehu = editAlarmInfoGroup.getHanteiHeHuFlg();
                // CW22-0052SI 移動 終了

                // 電文の発生復旧フラグが発生の場合
                // CW22-0052SI 修正開始
                //if (keihouSbtCd.isPowerfail() && hehu == HeHuFlgConstants.GENERATING) {
                if (hehu == HeHuFlgConstants.GENERATING) {
                // CW22-0052SI 修正終了

                    // テーブルの発生復旧フラグが発生の場合

                    if (MHH.isDebug()) {
                        MHH.debug("種別CD=停電・発生ルート");
                    }

                    //ビル停電管理Enの検索キー用BO
                    PowerfailManageSrchBO requestBO = new PowerfailManageSrchBO();
                    //ビル停電管理Enの検索用DAO
                    PowerfailManageSrchDAO srchDAO = new PowerfailManageSrchDAO();
                    //ビル停電管理En検索結果用BO
                    PowerfailManageInfoBO powerfailInfoBo = new PowerfailManageInfoBO();

                    // CW22-0052SI 移動 開始
                    // 電文共通項目検索初期処理
                    //AlarmBO comparam = new AlarmBO();
                    //List comresult = new ArrayList();
                    // 警報電文共通項目検索に必要な値をセットします。
                    //comparam.setBillRk(MultipurpCodeManager.BILL_RANK);
                    //comparam.setBillId(bilId);
                    //if (MHH.isDebug()) {
                    //    MHH.debug("ビルランク取得：" + comparam.getBillRk());
                    //}
                    // 共通電文項目情報を検索
                    //SelectBillDetailDAO comDetail = new SelectBillDetailDAO();
                    //comresult = (ArrayList)comDetail.select(conn, comparam);
                    //if (MHH.isDebug()) {
                    //    MHH.debug("共通電文項目取得：" + comresult);
                    //}
                    //共通電文項目BO
                    //AlarmBO alarmBO = new AlarmBO();
                    //共通電文項目の受け取り
                    //Iterator iterator = comresult.iterator();
                    //if (iterator.hasNext()) {
                    //    alarmBO = (AlarmBO)iterator.next();
                    //}
                    // CW22-0052SI 移動 終了

                    //ビル停電管理の検索条件の挿入
                    requestBO.setBillId(bilId);
                    requestBO.setSotiID(sotiId);
                    //ビル停電管理の呼び出し
                    Iterator it;
                    it = srchDAO.select(conn, requestBO).iterator();

                    //停電管理Enに情報が管理されている場合
                    if (it.hasNext()) {
                        //電文作成フラグに『発生（2回目以降）』をセット
                        int genRestFlg = NOTSYO_GEN;

                        //ビル停電管理Enからの情報を取得
                        powerfailInfoBo = (PowerfailManageInfoBO)it.next();

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電管理情報取得：" + powerfailInfoBo);
                        }

                        if (MHH.isDebug()) {
                            MHH.debug("停電回数：" + powerfailInfoBo.getTidenNum());
                        }

                        //最新警報確認日時設定
                        if (powerfailInfoBo.getTidenNum() >= 2) {

                            if (MHH.isDebug()) {
                                MHH.debug("停電回数2回以上です");
                                MHH.debug("最新発生警報：" + powerfailInfoBo.getSaiTKeihoHatId());
                            }

                            // CW22-0052SI 変更 開始
                            //最新発生警報確認日時、最新復旧警報確認日時がなかった場合の処理
                            //if (powerfailInfoBo.getSaiTKeihoHatKakuDt() == null
                            //        || powerfailInfoBo.getSaiTKeihoFukKakuDt() == null) {

                                //確認なしにする処理(警報履歴情報更新)
                                //PowerfailAlarmHistoryUpdBO alarmUpdBO = new PowerfailAlarmHistoryUpdBO();
                                //PowerfailAlarmHistoryUpdDAO alarmUpdDAO = new PowerfailAlarmHistoryUpdDAO(null);
                                //検索条件の取得
                                //alarmUpdBO.setKeihoId(powerfailInfoBo.getSaiTKeihoHatId());
                                //警報履歴情報の更新
                                //alarmUpdDAO.update(conn, alarmUpdBO, true);
                            //}

                            //検索条件の取得(最新発生警報ID無)
                            if (powerfailInfoBo.getSaiTKeihoHatKakuDt() == null) {
                                //確認なしにする処理(警報履歴情報更新)
                                PowerfailAlarmHistoryUpdBO alarmGenUpdBO = new PowerfailAlarmHistoryUpdBO();
                                PowerfailAlarmHistoryUpdDAO alarmGenUpdDAO = new PowerfailAlarmHistoryUpdDAO(null);
                                alarmGenUpdBO.setKeihoId(powerfailInfoBo.getSaiTKeihoHatId());
                                //警報履歴情報の更新
                                alarmGenUpdDAO.update(conn, alarmGenUpdBO, true);
                            }

                            //検索条件の取得(最新復旧警報ID無)
                            if (powerfailInfoBo.getSaiTKeihoFukKakuDt() == null) {
                                //確認なしにする処理(警報履歴情報更新)
                                PowerfailAlarmHistoryUpdBO alarmResUpdBO = new PowerfailAlarmHistoryUpdBO();
                                PowerfailAlarmHistoryUpdDAO alarmResUpdDAO = new PowerfailAlarmHistoryUpdDAO(null);
                                alarmResUpdBO.setKeihoId(powerfailInfoBo.getSaiTKeihoFukId());
                                //警報履歴情報の更新
                                alarmResUpdDAO.update(conn, alarmResUpdBO, true);
                            }
                            // CW22-0052SI 変更 終了

                        }

                        if (MHH.isDebug()) {
                            MHH.debug("停電・発生の電文作成を行います");
                        }

                        //電文編集
                        // CW22-0052SI 変更 開始
                        //powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                        //        powerfailBO, alarmBO, powerfailInfoBo, itemGetDtBO, itemGetBO,
                        //        genRestFlg, hehu, ewopccd);
                        powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                                //v3_2-365 修正行
                                //powerfailBO, powerfailInfoBo, itemGetDtBO, genRestFlg);
                                powerfailBO, powerfailInfoBo, itemGetDtBO, conn, genRestFlg);
                        // CW22-0052SI 変更 終了

                        if (MHH.isDebug()) {
                            MHH.debug("停電・発生の電文作成は終了しました");
                        }

                        //ビル停電管理更新処理
                        PowerfailManageInfoBO paramBo = new PowerfailManageInfoBO();
                        PowerfailManageGenUpdDAO bilPowerfailManageGenUpdDAO = new PowerfailManageGenUpdDAO(null);

                        //ビルＩＤ
                        paramBo.setBillId(bilId);
                        //監視装置ＩＤ
                        paramBo.setSotiId(sotiId);
                        // CW22-0052SI 変更 開始
                        //停電回数
                        //paramBo.setTidenNum(powerfailInfoBo.getTidenNum() + 1);
                        //停電回数(最大6桁)
                        if (powerfailInfoBo.getTidenNum() >= 999999) {
                            paramBo.setTidenNum(powerfailInfoBo.getTidenNum());
                        } else {
                            paramBo.setTidenNum(powerfailInfoBo.getTidenNum() + 1);
                        }
                        // CW22-0052SI 変更 終了
                        //最新発生警報ＩＤ
                        paramBo.setSaiTKeihoHatId(editAlarmInfoGroup.getKeihoId());
                        //最新発生日時
                        paramBo.setSaiTKeihoHatDt(editAlarmInfoGroup.getTourokuMdt());
                        //最新発生日時識別
                        paramBo.setSaiTKeihoHatDTSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        //最新発生確認日時
                        if (gyoSotiFlg == GykFlgConstants.FLAG_ON) {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡装置フラグはONです。システム日付をセットします");
                            }
                            paramBo.setSaiTKeihoHatKakuDt(new Timestamp(System.currentTimeMillis()));
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡装置フラグはOFFです。NULLをセットします");
                            }
                            paramBo.setSaiTKeihoHatKakuDt(null);
                        }
                        // CW22-0052SI 削除 開始
                        //最新復旧警報ＩＤ
                        //paramBo.setSaiTKeihoFukId(NullValueConstants.INT_NULL);
                        //最新復旧日時
                        //paramBo.setSaiTKeihoFukDt(null);
                        //最新復旧日時識別
                        //paramBo.setSaiTKeihoFukDtSbt(NullValueConstants.INT_NULL);
                        // CW22-0052SI 削除 終了
                        //最新復旧確認日時
                        paramBo.setSaiTKeihoFukKakuDt(null);
                        //累積日時識別
                        if (powerfailInfoBo.getTotalDtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                            if (MHH.isDebug()) {
                                MHH.debug("停電Enの累積日時は初期です。累積日時識別をセットします");
                            }
                            paramBo.setTotalDtSbt(powerfailInfoBo.getTotalDtSbt());
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("停電Enの累積日時は変化です。警報日時識別をセットします");
                            }
                            paramBo.setTotalDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        }
                        // レコード更新者
                        paramBo.setRecUpdateId(FunctionConstants.INFO_POWERFAILMANAGE_ID);

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電Enの更新を行います");
                            MHH.debug("更新内容：" + paramBo);
                        }

                        // update処理
                        bilPowerfailManageGenUpdDAO.update(conn, paramBo);

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電Enの更新は終了しました");
                        }

                    //停電管理がされいていない場合
                    } else {

                        if (MHH.isDebug()) {
                            MHH.debug("停電・発生の初回電文作成を行います");
                        }

                        //0:初回発生
                        int genRestFlg = SYOKAI_GEN;
                        //電文編集
                        // CW22-0052SI 変更 開始
                        //powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                        //        powerfailBO, alarmBO, powerfailInfoBo, itemGetDtBO, itemGetBO,
                        //        genRestFlg, hehu, ewopccd);
                        powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                                //v3_2-365 修正行
                                //powerfailBO, powerfailInfoBo, itemGetDtBO, genRestFlg);
                                powerfailBO, powerfailInfoBo, itemGetDtBO, conn, genRestFlg);
                        // CW22-0052SI 変更 終了

                        if (MHH.isDebug()) {
                            MHH.debug("停電・発生の初回電文作成は終了しました");
                        }

                        //ビル停電管理登録処理
                        PowerfailManageInfoBO entryBO = new PowerfailManageInfoBO();
                        PowerfailManageFukNotEntryDAO bilPowerfailManageEntryDAO
                                            = new PowerfailManageFukNotEntryDAO();

                        //初回
                        //ビルＩＤ
                        entryBO.setBillId(bilId);
                        //監視装置ＩＤ
                        entryBO.setSotiId(sotiId);
                        //初回発生警報ＩＤ
                        entryBO.setSyoTKeihoHatId(editAlarmInfoGroup.getKeihoId());
                        //初回発生日時
                        entryBO.setSyoTKeihoHatDt(editAlarmInfoGroup.getTourokuMdt());
                        //初回発生日時識別
                        entryBO.setSyoTKeihoHatDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        //初回発生確認日時
                        if (gyoSotiFlg == GykFlgConstants.FLAG_ON) {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはONです。システム日付をセットします");
                            }
                            entryBO.setSyoTKeihoHatKakuDt(new Timestamp(System.currentTimeMillis()));
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはOFFです。NULLをセットします");
                            }
                            entryBO.setSyoTKeihoHatKakuDt(null);
                        }
                        // CW22-0052SI 削除 開始
                        //初回復旧警報ＩＤ
                        //entryBO.setSyoTKeihoFukId(NullValueConstants.INT_NULL);
                        //初回復旧確認日時
                        //entryBO.setSyoTKeihoFukKakuDt(null);
                        // CW22-0052SI 削除 終了
                        //停電回数
                        entryBO.setTidenNum(ONE);
                        //最新発生警報ＩＤ
                        entryBO.setSaiTKeihoHatId(editAlarmInfoGroup.getKeihoId());
                        //最新発生日時
                        entryBO.setSaiTKeihoHatDt(editAlarmInfoGroup.getTourokuMdt());
                        //最新発生日時識別
                        entryBO.setSaiTKeihoHatDTSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        //最新発生確認日時
                        if (gyoSotiFlg == GykFlgConstants.FLAG_ON) {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはONです。システム日付をセットします");
                            }
                            entryBO.setSaiTKeihoHatKakuDt(new Timestamp(System.currentTimeMillis()));
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはOFFです。NULLをセットします");
                            }
                            entryBO.setSaiTKeihoHatKakuDt(null);
                        }
                        // CW22-0052SI 削除 開始
                        //最新復旧警報ＩＤ
                        //entryBO.setSaiTKeihoFukId(NullValueConstants.INT_NULL);
                        //最新復旧日時
                        //entryBO.setSaiTKeihoFukDt(null);
                        //最新復旧日時識別
                        //entryBO.setSaiTKeihoFukDtSbt(NullValueConstants.INT_NULL);
                        // CW22-0052SI 削除 終了
                        //最新復旧確認日時
                        entryBO.setSaiTKeihoFukKakuDt(null);
                        //累積経過秒
                        entryBO.setTotalSec(ZERO);
                        //累積日時識別
                        entryBO.setTotalDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        //insert処理

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電管理Enのデータ新規作成を行います");
                            MHH.debug("作成内容：" + entryBO);
                        }

                        //ビル停電管理更新処理（初回）
                        bilPowerfailManageEntryDAO.insert(conn, entryBO);

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電管理Enのデータ新規作成は終了しました");
                        }

                    }
                    // ビル停電管理電文リストへaddする
                    sendList.add(powerfailBO);

                } else if (hehu == HeHuFlgConstants.RESTORATION) {
                    // テーブルの発生復旧フラグが復旧の場合

                    if (MHH.isDebug()) {
                        MHH.debug("種別CD=停電・復旧ルート");
                    }

                    // 不正電文の場合は現電文の処理を終了する
                    if (editAlarmInfoGroup.getHAKeihoId() == NullValueConstants.LONG_NULL) {
                        if (MHH.isDebug()) {
                            MHH.debug("不正電文受信メッセージを表示します");
                        }

                        //不正電文ログ表示
                        writeErrorLogMsg(FUNCTION_NAME);
                        continue;

                    }
                    //ビル停電管理Enの検索キー用BO
                    PowerfailManageSrchBO requestBO = new PowerfailManageSrchBO();
                    //ビル停電管理Enの検索用DAO
                    PowerfailManageSrchDAO srchDAO = new PowerfailManageSrchDAO();
                    //ビル停電管理En検索結果用BO
                    PowerfailManageInfoBO powerfailInfoBo = new PowerfailManageInfoBO();

                    // CW22-0052SI 削除 開始
                    // 電文共通項目検索初期処理
                    //AlarmBO comparam = new AlarmBO();
                    //List comresult = new ArrayList();

                    // 警報電文共通項目検索に必要な値をセットします。
                    //comparam.setBillRk(MultipurpCodeManager.BILL_RANK);
                    //comparam.setBillId(bilId);

                    //if (MHH.isDebug()) {
                    //    MHH.debug("ビルランク取得：" + comparam.getBillRk());
                    //}

                    // 共通電文項目情報を検索
                    //SelectBillDetailDAO comDetail = new SelectBillDetailDAO();
                    //comresult = (ArrayList)comDetail.select(conn, comparam);

                    //if (MHH.isDebug()) {
                    //    MHH.debug("共通電文項目取得：" + comresult);
                    //}

                    //共通電文項目
                    //AlarmBO alarmBO = new AlarmBO();
                    //共通電文項目の受け取り
                    //Iterator ite = comresult.iterator();
                    //if (ite.hasNext()) {
                    //    alarmBO = (AlarmBO)ite.next();
                    //}
                    // CW22-0052SI 削除 終了

                    //検索条件の挿入
                    requestBO.setBillId(bilId);
                    requestBO.setSotiID(sotiId);

                    Iterator it = null;
                    //ビル停電管理Eの呼び出し
                    //ビル停電管理更新処理
                    it = srchDAO.select(conn, requestBO).iterator();

                    //ビルＩＤ、装置ＩＤが停電管理Enに存在するかの確認
                    if (it.hasNext()) {
                        //ID確認後
                        powerfailInfoBo = (PowerfailManageInfoBO)it.next();

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電管理情報取得：" + powerfailInfoBo);
                        }

                        //2:復旧
                        int genRestFlg = FUK_RES;

                        if (MHH.isDebug()) {
                            MHH.debug("停電・復旧の電文作成を行います");
                        }

                        //電文編集
                        // CW22-0052SI 変更 開始
                        //powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                        //        powerfailBO, alarmBO, powerfailInfoBo, itemGetDtBO, itemGetBO,
                        //        genRestFlg, hehu, ewopccd);
                        powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                                //v3_2-365 修正行
                                //powerfailBO, powerfailInfoBo, itemGetDtBO, genRestFlg);
                                powerfailBO, powerfailInfoBo, itemGetDtBO, conn, genRestFlg);
                        // CW22-0052SI 変更 終了

                        if (MHH.isDebug()) {
                            MHH.debug("停電・復旧の電文作成は終了しました");
                        }

                        //ビル停電管理更新処理(復旧)
                        PowerfailManageInfoBO resUpdBO = new PowerfailManageInfoBO();
                        //ビル停電管理復旧更新用DAO
                        PowerfailManageRestUpdDAO bilPowerfailManageRestUpdDAO
                            = new PowerfailManageRestUpdDAO(null);

                        //復旧
                        //ビルＩＤ
                        resUpdBO.setBillId(bilId);
                        //監視装置ＩＤ
                        resUpdBO.setSotiId(sotiId);
                        //初回復旧警報ＩＤ
                        if (powerfailInfoBo.getTidenNum() == 1) {
                            if (MHH.isDebug()) {
                                MHH.debug("初回復旧警報です。電文警報ＩＤをセットします");
                            }
                            resUpdBO.setSyoTKeihoFukId(editAlarmInfoGroup.getKeihoId());
                            // CW22-0052SI 移動 開始
                            if (!(powerfailInfoBo.getSyoTKeihoFukKakuDt() == null)) {
                                if (MHH.isDebug()) {
                                    MHH.debug("初回復旧確認日時はNULLではありません。Enのデータをセットします");
                                }
                                resUpdBO.setSyoTKeihoFukKakuDt(powerfailInfoBo.getSyoTKeihoFukKakuDt());
                            } else {
                                if (gyoSotiFlg == GykFlgConstants.FLAG_ON) {
                                    if (MHH.isDebug()) {
                                        MHH.debug("初回復旧確認日時はNULL、業拡はONです。サーバのデータをセットします");
                                    }
                                    resUpdBO.setSyoTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                                } else {
                                    if (MHH.isDebug()) {
                                        MHH.debug("初回復旧確認日時はNULLです。Enのデータをセットします");
                                    }
                                    resUpdBO.setSyoTKeihoFukKakuDt(powerfailInfoBo.getSyoTKeihoFukKakuDt());
                                }
                            }
                            // CW22-0052SI 移動 終了
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("初回復旧警報ではありません。Enの初回復旧警報ＩＤをセットします");
                            }
                            resUpdBO.setSyoTKeihoFukId(powerfailInfoBo.getSyoTKeihoFukId());
                            // CW22-0052SI 追加 開始
                            resUpdBO.setSyoTKeihoFukKakuDt(powerfailInfoBo.getSyoTKeihoFukKakuDt());
                            // CW22-0052SI 追加 終了
                        }
                        // CW22-0052SI 移動 開始
                        //初回復旧確認日時
                        //if (!(powerfailInfoBo.getSyoTKeihoFukKakuDt() == null)) {
                        //    if (MHH.isDebug()) {
                        //        MHH.debug("初回復旧確認日時はNULLではありません。Enのデータをセットします");
                        //    }
                        //    resUpdBO.setSyoTKeihoFukKakuDt(powerfailInfoBo.getSyoTKeihoFukKakuDt());
                        //} else {
                        //    if (gykFlg == GykFlgConstants.FLAG_ON) {
                        //        if (MHH.isDebug()) {
                        //            MHH.debug("初回復旧確認日時はNULL、業拡はONです。サーバのデータをセットします");
                        //        }
                        //        resUpdBO.setSyoTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                        //    } else {
                        //        if (MHH.isDebug()) {
                        //            MHH.debug("初回復旧確認日時はNULLです。Enのデータをセットします");
                        //        }
                        //        resUpdBO.setSyoTKeihoFukKakuDt(powerfailInfoBo.getSyoTKeihoFukKakuDt());
                        //    }
                        //}
                        // CW22-0052SI 移動 終了
                        //最新復旧警報ＩＤ
                        resUpdBO.setSaiTKeihoFukId(editAlarmInfoGroup.getKeihoId());
                        //最新復旧日時
                        resUpdBO.setSaiTKeihoFukDt(editAlarmInfoGroup.getTourokuMdt());
                        //最新復旧日時識別
                        resUpdBO.setSaiTKeihoFukDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        //最新復旧確認日時
                        if (gyoSotiFlg == GykFlgConstants.FLAG_ON
                                && powerfailInfoBo.getSaiTKeihoFukKakuDt() == null) {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはONです。サーバ日時をセットします");
                                MHH.debug("停電管理Enの初回復旧確認日時はnullです");
                            }
                            resUpdBO.setSaiTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはOFFです。NULLをセットします");
                            }
                            resUpdBO.setSaiTKeihoFukKakuDt(null);
                        }
                        //累積経過秒
                        long ruiSec = powerfailInfoBo.getTotalSec();
                        //LONG型からINT型へとキャストしているが、これはgetTime（LONG型）の計算があるため
                        ruiSec = ruiSec + (editAlarmInfoGroup.getTourokuMdt().getTime() / 1000
                                - powerfailInfoBo.getSaiTKeihoHatDt().getTime() / 1000);
                        //最大値の確認
                        if (99999999 <= ruiSec) {
                            ruiSec = 99999999;
                        // CW22-0052SI 追加 開始
                        //}
                        //最小値の確認
                        } else if (0 > ruiSec) {
                            ruiSec = 0;
                        }
                        // CW22-0052SI 追加 終了
                        resUpdBO.setTotalSec((int)ruiSec);
                        //累積日時識別
                        if (powerfailInfoBo.getTotalDtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                            if (MHH.isDebug()) {
                                MHH.debug("累積日時識別は初期です。Enのデータをセットします");
                            }
                           resUpdBO.setTotalDtSbt(powerfailInfoBo.getTotalDtSbt());
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("累積日時識別は変化です。電文のデータをセットします");
                            }
                            resUpdBO.setTotalDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        }
                        //レコード更新者
                        resUpdBO.setRecUpdateId(FunctionConstants.INFO_POWERFAILMANAGE_ID);

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電Enの更新を行います");
                            MHH.debug("更新内容：" + resUpdBO);
                        }

                        // update
                        //ビル停電管理更新処理
                        bilPowerfailManageRestUpdDAO.update(conn, resUpdBO);

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電Enの更新は終了しました");
                        }

                        // ビル停電管理電文リストへaddする
                        sendList.add(powerfailBO);

                    } else {

                        if (MHH.isDebug()) {
                            // CW22-0052SI 変更 開始
                            //MHH.debug("種別CD=停電・復旧（不正電文判定ルート）");
                            MHH.debug("種別CD=停電・復旧（発生無し復旧ルート）");
                            // CW22-0052SI 変更 終了
                        }

                        int genRestFlg = NOTHAT_RES;

                        if (MHH.isDebug()) {
                            MHH.debug("発生無し復旧の電文作成を行います");
                        }

                        //電文編集(復旧発生なし)
                        // CW22-0052SI 変更 開始
                        //powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                        //        powerfailBO, alarmBO, powerfailInfoBo, itemGetDtBO, itemGetBO,
                        //        genRestFlg, hehu, ewopccd);
                        powerfailAlarmInfoBOEdit(editAlarmInfoGroup, alarmInfoGroup,
                                //v3_2-365 修正行
                                //powerfailBO, powerfailInfoBo, itemGetDtBO, genRestFlg);
                                powerfailBO, powerfailInfoBo, itemGetDtBO, conn, genRestFlg);
                        // CW22-0052SI 変更 終了

                        if (MHH.isDebug()) {
                           MHH.debug("発生無し復旧の電文作成は終了しました");
                        }

                        //ビル停電管理登録処理
                        PowerfailManageInfoBO entryBO = new PowerfailManageInfoBO();
                        PowerfailManageEntryDAO bilPowerfailManageEntryDAO = new PowerfailManageEntryDAO();

                        //ビルＩＤ
                        entryBO.setBillId(bilId);
                        //監視装置ＩＤ
                        entryBO.setSotiId(sotiId);
                        //初回発生警報ＩＤ
                        entryBO.setSyoTKeihoHatId(editAlarmInfoGroup.getHAKeihoId());
                        //初回発生日時
                        entryBO.setSyoTKeihoHatDt(editAlarmInfoGroup.getTourokuMdt());
                        // CW22-0052SI 変更 開始
                        //初回発生日時識別
                        //entryBO.setSyoTKeihoHatDtSbt(MikakuFlgConstants.NOT_CONFIRMED);
                        entryBO.setSyoTKeihoHatDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);
                        // CW22-0052SI 変更 終了
                        //初回発生確認日時
                        entryBO.setSyoTKeihoHatKakuDt(editAlarmInfoGroup.getTourokuMdt());
                        //初回復旧警報ＩＤ
                        entryBO.setSyoTKeihoFukId(editAlarmInfoGroup.getKeihoId());
                        //初回復旧確認日時
                        if (gyoSotiFlg == GykFlgConstants.FLAG_ON) {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはONです。システム日付をセットします");
                            }
                            entryBO.setSyoTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはOFFです。NULLをセットします");
                            }
                            entryBO.setSyoTKeihoFukKakuDt(null);
                        }
                        //停電回数
                        entryBO.setTidenNum(ONE);
                        //最新発生警報ＩＤ
                        entryBO.setSaiTKeihoHatId(editAlarmInfoGroup.getHAKeihoId());
                        //最新発生日時
                        entryBO.setSaiTKeihoHatDt(editAlarmInfoGroup.getTourokuMdt());
                        //最新発生日時識別
                        // CW22-0052SI 変更 開始
                        //entryBO.setSaiTKeihoHatDTSbt(MikakuFlgConstants.NOT_CONFIRMED);
                        entryBO.setSaiTKeihoHatDTSbt(KeihoDtSbtFlgConstants.INIT_INFO);
                        //最新発生確認日時
                        //if (gyoSotiFlg == GykFlgConstants.FLAG_ON) {
                        //    if (MHH.isDebug()) {
                        //        MHH.debug("業拡フラグはONです。システム日付をセットします");
                        //    }
                        //    entryBO.setSaiTKeihoHatKakuDt(new Timestamp(System.currentTimeMillis()));
                        //} else {
                        //    if (MHH.isDebug()) {
                        //        MHH.debug("業拡フラグはOFFです。NULLをセットします");
                        //    }
                        //    entryBO.setSaiTKeihoHatKakuDt(null);
                        //}
                        entryBO.setSaiTKeihoHatKakuDt(editAlarmInfoGroup.getTourokuMdt());
                        // CW22-0052SI 変更 終了
                        //最新復旧警報ＩＤ
                        entryBO.setSaiTKeihoFukId(editAlarmInfoGroup.getKeihoId());
                        //最新復旧日時
                        entryBO.setSaiTKeihoFukDt(editAlarmInfoGroup.getTourokuMdt());
                        //最新復旧日時識別
                        // CW22-0052SI 変更 開始
                        //entryBO.setSaiTKeihoFukDtSbt(MikakuFlgConstants.NOT_CONFIRMED);
                        entryBO.setSaiTKeihoFukDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
                        // CW22-0052SI 変更 終了
                        //最新復旧確認日時
                        if (gyoSotiFlg == GykFlgConstants.FLAG_ON) {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはONです。システム日付をセットします");
                            }
                            entryBO.setSaiTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                        } else {
                            if (MHH.isDebug()) {
                                MHH.debug("業拡フラグはOFFです。NULLをセットします");
                            }
                            // CW22-0052SI 変更 開始
                            //entryBO.setSaiTKeihoHatKakuDt(null);
                            entryBO.setSaiTKeihoFukKakuDt(null);
                            // CW22-0052SI 変更 終了
                        }
                        //累積経過秒
                        entryBO.setTotalSec(ZERO);
                        //累積日時識別
                        // CW22-0052SI 変更 開始
                        //entryBO.setTotalDtSbt(MikakuFlgConstants.NOT_CONFIRMED);
                        entryBO.setTotalDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);
                        // CW22-0052SI 変更 終了
                        //insert処理

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電管理Enのデータ新規作成を行います");
                            MHH.debug("作成内容：" + entryBO);
                        }

                        //ビル停電管理更新処理
                        bilPowerfailManageEntryDAO.insert(conn, entryBO);

                        if (MHH.isDebug()) {
                            MHH.debug("ビル停電管理Enのデータ新規作成は終了しました");
                        }

                        // ビル停電管理電文リストへaddする
                        sendList.add(powerfailBO);
                    }
                }
            }

        if (MHH.isDebug()) {
            MHH.debug("M系異常処理開始します");
        }

        //Ｍ系異常起動
        MdatTrblRqetBC mKListBC = new MdatTrblRqetBC(context);
        mKListBC.action();

        //Ｍ系異常リスト取得
        ArrayList mKList = (ArrayList)context.get(MdatTrblRqetBC.SYSTEM_ABNORMALITY_KEY);

        if (MHH.isDebug()) {
            MHH.debug("M系異常処理結果：" + mKList);
            MHH.debug("M系異常処理終了しました");
        }

        //作成停電電文取得用
        PowerfailBO listBo = new PowerfailBO();

        //全ての電文数取得(M系電文挿入用)
        int sendListCnt = sendList.size();
        //全ての電文数取得(電文ループ用)
        int sendListLoopCnt = sendList.size();
        //M系異常があったかどうかの確認フラグ
        int mOnFlg = 0;

        for (int i = 0; i < mKList.size(); i++) {

            if (MHH.isDebug()) {
                MHH.debug("M系リスト数：" + sendListCnt);
                MHH.debug("現在回転数：" + i);
            }

            // Ｍ系異常のビルＩＤ、装置ＩＤの取得
            AlarmCommunicateInfoBO mkListGroup = (AlarmCommunicateInfoBO)mKList.get(i);

            String mkbilId = mkListGroup.getBillId();
            String mksotiId = mkListGroup.getSotiId();
            int mksitenCd = mkListGroup.getSitenCd();
            int mkeigyoCd = mkListGroup.getEigyoCd();
            int mkscCd = mkListGroup.getScCd();

            if (MHH.isDebug()) {
                MHH.debug("M系リストビルID：" + mkbilId);
                MHH.debug("M系リスト監視装置ID：" + mksotiId);
            }

            mOnFlg = 0;

            // 以下、停電電文リスト数分だけ繰り返す
            for (int j = 0; j < sendListLoopCnt; j++) {

                if (MHH.isDebug()) {
                    MHH.debug("停電電文数：" + sendListLoopCnt);
                    MHH.debug("現在回転数：" + j);
                }

                //共通部・リスト部取得
                listBo = (PowerfailBO)sendList.get(j);
                //リスト部取得
                PowerfailDetailBO listDetailBO =
                    (PowerfailDetailBO)listBo.getDetailList().get(0);

                // ビルIDを取得
                String bilId = listBo.getBillId();
                // 判定用監視装置IDにセット
                String sotiId = listDetailBO.getKansiId();

                if (MHH.isDebug()) {
                    MHH.debug("停電電文ビルID：" + bilId);
                    MHH.debug("停電電文監視装置ID：" + sotiId);
                }

                // 警報とＭ系異常のＩＤの確認
                if (mkbilId.equals(bilId) && mksotiId.equals(sotiId)) {
                    // 一致したならば、M系フラグを設定し、BOへ
                    // 停電管理電文のＭ系異常にリストのＭ系異常を設定
                    listDetailBO.setMTroublecFlg(mkListGroup.getHeHuFlg());
                    mOnFlg = 1;

                    if (MHH.isDebug()) {
                        MHH.debug("M系・停電合致：" + listDetailBO);
                    }

                    break;
                }

            }
            //電文上にリストがなければ、M系異常電文を作成する
            if (mOnFlg == 0) {

                PowerfailBO powerfailBO = new PowerfailBO();
                PowerfailDetailBO powerfailDetailBO = new PowerfailDetailBO();
                // 電文編集(Ｍ系異常)
                //東西ＯＰＣコード
                powerfailBO.setOpcSbtCd(ewopccd);
                //ブロック支店ＣＤ
                powerfailBO.setSitenCd(mksitenCd);
                //県域支店ＣＤ
                powerfailBO.setEigyoCd(mkeigyoCd);
                //サービスセンタＣＤ
                powerfailBO.setScCd(mkscCd);
                // 電文種別
                powerfailBO.setMessageKind(MessageKindConstants.POWERFAIL_STATUS_CHG);
                // ビルＩＤ
                powerfailBO.setBillId(mkbilId);
                // CW22-0137SI 変更 開始
                //業拡装置有無フラグ
                //powerfailBO.setGyokakuFlg(gyoBillFlg);
                gyoBillFlg = getgyokakuFlg(conn, mkbilId);
                // CW22-0137SI 追加 終了
                powerfailBO.setGyokakuFlg(gyoBillFlg);
                // 監視装置ＩＤ
                powerfailDetailBO.setKansiId(mksotiId);
                // Ｍ系異常
                powerfailDetailBO.setMTroublecFlg(mkListGroup.getHeHuFlg());
                // CW22-0137SI 変更 開始
                // 装置資産管理会社CD
                //powerfailDetailBO.setSisnkaiSoCd(sisnSoti);
                // 業拡装置フラグ
                //powerfailDetailBO.setGyksotiFlg(gyoSotiFlg);
                // 停電リストの装置ID・ビルIDより
                // 資産管理会社CD・業拡組織フラグを取得
                MdatSisnkaiSrchDAO mdatSisnkaiSrchDAO = new MdatSisnkaiSrchDAO();
                MdatSisnkaiSrchBO mdatSisnkaiSrchBO = new MdatSisnkaiSrchBO();
                mdatSisnkaiSrchBO.setSotiID(mksotiId);
                mdatSisnkaiSrchBO.setBillId(mkbilId);
                Iterator it = null;
                it = mdatSisnkaiSrchDAO.select(conn, mdatSisnkaiSrchBO).iterator();
                if (it.hasNext()) {
                    mdatSisnkaiSrchBO = (MdatSisnkaiSrchBO)it.next();
                    //資産管理会社CD（装置）
                    powerfailDetailBO.setSisnkaiSoCd(mdatSisnkaiSrchBO.getSisnkaiCD());
                    //業拡組織フラグ
                    powerfailDetailBO.setGyksotiFlg(mdatSisnkaiSrchBO.getGykFlg());
                } else {
                    //資産管理会社CD（装置）
                    powerfailDetailBO.setSisnkaiSoCd(NullValueConstants.INT_NULL);
                    //業拡組織フラグ
                    powerfailDetailBO.setGyksotiFlg(NullValueConstants.INT_NULL);
                }
                // CW22-0137SI 変更 終了
                // ビル停電管理電文リストへaddする
                ArrayList powerfailDetailList = new ArrayList();
                powerfailDetailList.add(powerfailDetailBO);
                powerfailBO.setDetailList(powerfailDetailList);
                sendList.add(sendListCnt, powerfailBO);
                sendListCnt++;

                if (MHH.isDebug()) {
                    MHH.debug("M系・停電不合：" + powerfailBO);
                }

            }
        }

        // 編集用リスト
        ArrayList editsendList = new ArrayList();
        // リストをまとめる処理
        editsendList = editList(sendList);
        // コンテキストへＰｕｔする
        context.put("POWER_ALARM_LIST_KEY", editsendList);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }

        //CW22-0052SI 追加 開始
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CW22-0052SI 追加 終了
    }

    /**
     * <p>[概 要] リストをまとめる処理をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sendList 停電電文リスト
     * @return 編集リスト結果
     */
    private ArrayList editList(List sendList) {

        //比較用BO（親）
        PowerfailBO powerfailBo1 = new PowerfailBO();
        //比較用BO（子）
        PowerfailBO powerfailBo2 = new PowerfailBO();

        // 編集用リスト
        ArrayList editsendList = new ArrayList();

        // リストをまとめる処理
        //比較親リスト回数取得
        for (int i = 0; i < sendList.size(); i++) {

            // リストの内容の取得（親）
            powerfailBo1 = (PowerfailBO)sendList.get(i);
            // リストの内容の取得（子）
            if (!editsendList.isEmpty()) {
                powerfailBo2 = (PowerfailBO)editsendList.get(0);
            } else {
                //初回のみ無条件にデータ挿入
                editsendList.add(powerfailBo1);
                continue;
            }

            // ビルIDを取得
            String bilId = powerfailBo1.getBillId();
            // 電文種別を取得
            int messageKind = powerfailBo1.getMessageKind();
            // 確認用フラグ
            //int breakFlg = 0;
            boolean confirmFlg = false;
            // 編集用リスト数の取得
            int j = 0;

            //子リスト数分ループ
            for (j = 0; j < editsendList.size(); j++) {

                powerfailBo2 = (PowerfailBO)editsendList.get(j);
                // 編集用リストビルIDを取得
                String editbilId = powerfailBo2.getBillId();
                // 編集用リスト電文種別を取得
                int editmessageKind = powerfailBo2.getMessageKind();

                // 電文リストと編集用リストのビルIDと電文種別の検索
                if (bilId.equals(editbilId) && messageKind == editmessageKind) {
                    confirmFlg = true;
                    break;
                }
            }

            if (!confirmFlg) {
                //データが子リストになかった場合はそのまま返却リストに追記
                editsendList.add(powerfailBo1);
            } else {
                //編集用リストに挿入する処理
                //リストの内容をBOの入れる
                ArrayList detailSetList = (ArrayList)powerfailBo1.getDetailList();
                PowerfailDetailBO detailSetBO = (PowerfailDetailBO)detailSetList.get(0);
                powerfailBo2.addDetailList(detailSetBO);
                editsendList.set(j, powerfailBo2);
            }

        }
        return editsendList;
    }

    /**
     * <p>[概 要] 業拡装置フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param sisnSoti 装置管理会社CD
     * @return 業拡フラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int getGykFlg(DBConnection conn, int sisnSoti)
            throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment("BilPowerfailManageBC");

        SelectClause selClause = new SelectClause();
        selClause.column("A_GYK_FLG");

        WhereClause where = new WhereClause();
        where.intColumn("A_SISNKAI_CD").equal(sisnSoti);
        //CW22-0052SI 追加 開始
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        //CW22-0052SI 追加 終了

        try {
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_SISNKAI", selClause, where, hintClause).iterator();

            if (it.hasNext()) {
                Map map = (HashMap)it.next();
                return ((BigDecimal)map.get("A_GYK_FLG")).intValue();

            } else {
                return NullValueConstants.INT_NULL;
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 業拡装置有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param billId ビルＩＤ
     * @return 業拡装置有無フラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int getgyokakuFlg(DBConnection conn, String billId)
            throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment("BilPowerfailManageBC");

        SelectClause selClause = new SelectClause();
        selClause.column("A_GYOUKAKU_FLG");

        WhereClause where = new WhereClause();
        where.stringColumn("A_BILL_ID").equal(billId);
        //CW22-0052SI 追加 開始
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        //CW22-0052SI 追加 終了

        try {
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_KIKIBILL", selClause, where, hintClause).iterator();

            if (it.hasNext()) {
                Map map = (HashMap)it.next();
                return ((BigDecimal)map.get("A_GYOUKAKU_FLG")).intValue();

            } else {
                return NullValueConstants.INT_NULL;
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 設備Ｉ/Ｆを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param soutiId 監視装置ＩＤ
     * @return 設備Ｉ/Ｆ
     * @throws BusinessComponentException 実行に失敗した場合
     */
    private int getsotiIf(DBConnection conn, String soutiId)
            throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment("BilPowerfailManageBC");

        SelectClause selClause = new SelectClause();
        selClause.column("A_SOTI_IF_CD");

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(soutiId);
        //CW22-0052SI 追加 開始
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        //CW22-0052SI 追加 終了

        try {
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_SOTI", selClause, where, hintClause).iterator();

            if (it.hasNext()) {
                Map map = (HashMap)it.next();
                return ((BigDecimal)map.get("A_SOTI_IF_CD")).intValue();

            } else {
                return NullValueConstants.INT_NULL;
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 商用受電ビル(親ビル)か判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param billId ビルＩＤ
     * @return booleanフラグ
     * @throws BusinessComponentException 実行に失敗した場合
     */
    //CW22-0052SI 変更 開始
    //private String getKOBill(DBConnection conn, String billId)
    //        throws BusinessComponentException {
    private boolean isRecvelecJudge(DBConnection conn, String billId)
            throws BusinessComponentException {
    //CW22-0052SI 変更 終了

        //CW22-0052SI 追加 開始
        boolean billFlg = false;
        //CW22-0052SI 追加 終了

        HintClause hintClause = new HintClause();
        hintClause.setComment("BilPowerfailManageBC");

        //CW22-0052SI 変更 開始
        //SelectClause selClause = new SelectClause();
        //selClause.column("A_BILL_KO_ID");
        //WhereClause where = new WhereClause();
        //where.stringColumn("A_BILL_OYA_ID").equal(billId);
        SelectClause selClause = new SelectClause();
        selClause.column("A_BILL_OYA_ID");
        WhereClause where = new WhereClause();
        where.stringColumn("A_BILL_KO_ID").equal(billId);
        // 目的区分 = 停電
        where.intColumn("A_MOKTKI_KBN").equal(MoktkiKbnCdConstants.POWER_FAIL);
        //CW22-0052SI 変更 終了

        try {
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_BILL_TREE", selClause, where, hintClause).iterator();

            //CW22-0052SI 変更 開始
            //if (it.hasNext()) {
            //    Map map = (HashMap)it.next();
            //    return (map.get("A_BILL_KO_ID")).toString();
            //} else {
            //    return null;
            //}
            if (!it.hasNext()) {
            // ビル階層Enに対象ビルが子ビルとして登録されていない場合
            // 親ビルとして判断する。
                billFlg = true;
            }
            return billFlg;
            //CW22-0052SI 変更 終了

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 停電管理機能電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/18 李 哲換 v3_2-365 対応。</p>
     * @param group 受信した警報情報
     * @param alarmInfoGroup 警報情報
     * @param bo 停電管理機能電文
     * @param eBilTeidenBo ビル停電管理
     * @param itemGetDtBO 取得項目
     * @param conn コネクション
     * @param genRestFlg 初回、発生、復旧
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private void powerfailAlarmInfoBOEdit (AbstractEditAlarmInfoGroup group,
            AbstractAlarmInfoGroup alarmInfoGroup,
            PowerfailBO bo,
            // CW22-0052SI 削除 開始
            //AlarmBO alarmBO,
            // CW22-0052SI 削除 終了
            PowerfailManageInfoBO eBilTeidenBo,
            PowerfailDetailBO itemGetDtBO,
            // v3_2-365 追加 開始
            DBConnection conn,
            // v3_2-365 追加 終了
            // CW22-0052SI 削除 開始
            //PowerfailBO itemGetBO,
            // CW22-0052SI 削除 終了
            // CW22-0052SI 変更 開始
            //int genRestFlg,
            //int hehu,
            //int ewopccd) {
            int genRestFlg) throws BusinessComponentException {
            // CW22-0052SI 変更 終了

        //停電電文の繰り返し項目用
        ArrayList alarmDetaillist = new ArrayList();
        //ビル停電管理詳細情報
        PowerfailDetailBO powerfailDetailBO = new PowerfailDetailBO();

        // CW22-0052SI 移動 開始
        //電文種別
        //bo.setMessageKind(MessageKindConstants.POWERFAIL_ALARM);
        //ブロック支店ＣＤ
        //bo.setSitenCd(alarmInfoGroup.getSitenCd().getValue());
        //ブロック支店名称
        //bo.setSitenNm(alarmBO.getSitenNm());
        //県域支店ＣＤ
        //bo.setEigyoCd(alarmInfoGroup.getEigyoCd().getValue());
        //県域支店名称
        //bo.setEigyoNm(alarmBO.getEigyoNm());
        //サービスセンタＣＤ
        //bo.setScCd(alarmInfoGroup.getScCd().getValue());
        //サービスセンタ
        //bo.setScNm(alarmBO.getScNm());
        //ビルＩＤ
        //bo.setBillId(alarmInfoGroup.getBillId().getValue());
        //ビル名称
        //bo.setBillNm(alarmBO.getBillNm());
        //ビル読み仮名
        //bo.setBillKnm(alarmBO.getBillKnm());
        //ビルランクＣＤ
        //bo.setBlrankCd(alarmInfoGroup.getBlrankCd().getValue());
        //ビルランク
        //bo.setBillRk(alarmBO.getBillRk());
        //資産管理会社ＣＤ（ビル）
        //bo.setKSisnkaiCd(alarmBO.getKSisnkaiCd());
        //資産管理会社名称（ビル）
        //bo.setKSisnkaiNm(alarmBO.getKSisnkaiNm());
        //特定作業中フラグ
        //bo.setTokuteiOnFlg(alarmBO.getTokuteiOnFlg());
        //受電形態
        //bo.setReceivedType(itemGetBO.getReceivedType());
        //受電形態名称
        //bo.setReceivedTypeNm(itemGetBO.getReceivedTypeNm());
        //業拡装置有無フラグ
        //bo.setGyokakuFlg(itemGetBO.getGyokakuFlg());
        //東西ＯＰＣコード
        //bo.setOpcSbtCd(ewopccd);
        // CW22-0052SI 移動 終了
        //監視装置ＩＤ
        powerfailDetailBO.setKansiId(alarmInfoGroup.getSotiId().getValue());
        //設置フロアＣＤ
        powerfailDetailBO.setFloorCd(alarmInfoGroup.getFloorCd().getValue());
        //装置資産管理会社ＣＤ
        powerfailDetailBO.setSisnkaiSoCd(alarmInfoGroup.getSisnkaiSoCd().getValue());
        //装置資産管理事業所ＣＤ
        powerfailDetailBO.setSisnkaiOfficeCd(alarmInfoGroup.getSisnjgshCd().getValue());
        //設備Ｉ／Ｆ
        powerfailDetailBO.setSotiIfCd(itemGetDtBO.getSotiIfCd());
        //業拡装置フラグ
        powerfailDetailBO.setGyksotiFlg(itemGetDtBO.getGyksotiFlg());
        //警報識別
        powerfailDetailBO.setKeihoSibtCd(alarmInfoGroup.getKeihoSibtCd().getValue());
        //対応分類
        //powerfailDetailBO.setTaioubunruiCd(alarmInfoGroup.getTaioubunruiCd().getValue());
        // CW22-0137SI 変更 開始
        if (!alarmInfoGroup.getTaioubunruiCd().isNull()) {
            powerfailDetailBO.setTaioubunruiCd(alarmInfoGroup.getTaioubunruiCd().getValue());
        } else {
            powerfailDetailBO.setTaioubunruiCd(NullValueConstants.INT_NULL);
        }
        // CW22-0137SI 変更 終了
        //対応分類名称
        powerfailDetailBO.setTaioubunruiNm(alarmInfoGroup.getTaioubunruiNm().getValue());
        //発生・復旧フラグ
        // CW22-0052SI 変更 開始
        //powerfailDetailBO.setHanteiHeHuFlg(hehu);
        powerfailDetailBO.setHanteiHeHuFlg(group.getHanteiHeHuFlg());
        // CW22-0052SI 変更 終了
        //初回処理
        if (genRestFlg == SYOKAI_GEN) {

            //初回発生警報ＩＤ
            powerfailDetailBO.setFirstGenId(group.getKeihoId());
            //初回発生日時
            powerfailDetailBO.setFirstGenDate(group.getTourokuMdt());
            //初回発生日時識別
            powerfailDetailBO.setFirstGenDateFlg(alarmInfoGroup.getKeihodtSbt().getValue());
            //初回発生確認フラグ
            powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //初回復旧警報ＩＤ
            // CW22-0052SI 変更 開始
            //powerfailDetailBO.setFirstRestId(NullValueConstants.INT_NULL);
            powerfailDetailBO.setFirstRestId(NullValueConstants.LONG_NULL);
            // CW22-0052SI 変更 終了
            // CW22-0137SI 変更 開始
            //初回復旧確認フラグ
            //powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            powerfailDetailBO.setFirstRestFlg(NullValueConstants.INT_NULL);
            // CW22-0137SI 変更 開始
            //停電回数
            powerfailDetailBO.setTeidenNum(ONE);
            //累積経過秒
            powerfailDetailBO.setTotalSec(ZERO);
            //累積日時識別
            powerfailDetailBO.setTotalDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
            //最新発生警報ID
            powerfailDetailBO.setLatestGenId(group.getKeihoId());
            //最新発生日時
            powerfailDetailBO.setLatestGenDate(group.getTourokuMdt());
            //最新発生日時識別
            powerfailDetailBO.setLatestGenDateFlg(alarmInfoGroup.getKeihodtSbt().getValue());
            //最新発生確認フラグ
            powerfailDetailBO.setLatestGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //最新復旧警報ID
            powerfailDetailBO.setLatestRestId(NullValueConstants.LONG_NULL);
            //最新復旧日時
            powerfailDetailBO.setLatestRestDate(null);
            //最新復旧日時識別
            powerfailDetailBO.setLatestRestDateFlg(NullValueConstants.INT_NULL);
            // CW22-0137SI 変更 開始
            //最新復旧確認フラグ
            //powerfailDetailBO.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            powerfailDetailBO.setLatestRestFlg(NullValueConstants.INT_NULL);
            // CW22-0137SI 変更 終了

        } else if (genRestFlg == NOTSYO_GEN) {    //2回目以降発生処理

            //初回発生警報ＩＤ
            powerfailDetailBO.setFirstGenId(eBilTeidenBo.getSyoTKeihoHatId());
            //初回発生日時
            powerfailDetailBO.setFirstGenDate(eBilTeidenBo.getSyoTKeihoHatDt());
            //初回発生日時識別
            powerfailDetailBO.setFirstGenDateFlg(eBilTeidenBo.getSyoTKeihoHatDtSbt());
            //初回発生確認フラグ
            // CW22-0052SI 変更 開始
            //powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            if (eBilTeidenBo.getSyoTKeihoHatKakuDt() == null) {
                powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            } else {
                powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
            }
            // CW22-0052SI 変更 終了
            //初回復旧警報ＩＤ
            powerfailDetailBO.setFirstRestId(eBilTeidenBo.getSyoTKeihoFukId());
            //初回復旧確認フラグ
            // CW22-0052SI 変更 開始
            //powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //if (eBilTeidenBo.getSyoTKeihoHatKakuDt() == null) {
            if (eBilTeidenBo.getSyoTKeihoFukKakuDt() == null) {
                powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            } else {
                powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
            }
            // CW22-0052SI 変更 終了
            //停電回数(最大6桁)
            if (eBilTeidenBo.getTidenNum() >= 999999) {
                powerfailDetailBO.setTeidenNum(eBilTeidenBo.getTidenNum());
            } else {
                powerfailDetailBO.setTeidenNum(eBilTeidenBo.getTidenNum() + 1);
            }
            //累積経過秒
            powerfailDetailBO.setTotalSec(eBilTeidenBo.getTotalSec());
            //累積日時識別
            if (eBilTeidenBo.getTotalDtSbt() == KeihoDtSbtFlgConstants.CHG_INFO) {
                if (MHH.isDebug()) {
                    // CW22-0052SI 変更 開始
                    //MHH.debug("累積日時識別は初期です。電文のデータをセットします");
                    MHH.debug("累積日時識別は変化です。電文のデータをセットします");
                    // CW22-0052SI 変更 終了
                }
                powerfailDetailBO.setTotalDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());
            } else {
                if (MHH.isDebug()) {
                    // CW22-0052SI 変更 開始
                    //MHH.debug("累積日時識別は変化です。Enのデータをセットします");
                    MHH.debug("累積日時識別は初期です。Enのデータをセットします");
                    // CW22-0052SI 変更 終了
                }
                powerfailDetailBO.setTotalDtSbt(eBilTeidenBo.getTotalDtSbt());
            }

            //最新発生警報ID
            powerfailDetailBO.setLatestGenId(group.getKeihoId());
            //最新発生日時
            powerfailDetailBO.setLatestGenDate(group.getTourokuMdt());
            //最新発生日時識別
            powerfailDetailBO.setLatestGenDateFlg(alarmInfoGroup.getKeihodtSbt().getValue());
            //最新発生確認フラグ
            powerfailDetailBO.setLatestGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //最新復旧警報ID
            powerfailDetailBO.setLatestRestId(NullValueConstants.LONG_NULL);
            //最新復旧日時
            powerfailDetailBO.setLatestRestDate(null);
            //最新復旧日時識別
            powerfailDetailBO.setLatestRestDateFlg(NullValueConstants.INT_NULL);
            // CW22-0137SI 変更 開始
            //最新復旧確認フラグ
            //powerfailDetailBO.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            powerfailDetailBO.setLatestRestFlg(NullValueConstants.INT_NULL);
            // CW22-0137SI 変更 終了

        } else if (genRestFlg == FUK_RES) {    //初回復旧・2回目以降復旧処理

            //初回発生警報ＩＤ
            powerfailDetailBO.setFirstGenId(eBilTeidenBo.getSyoTKeihoHatId());
            //初回発生日時
            powerfailDetailBO.setFirstGenDate(eBilTeidenBo.getSyoTKeihoHatDt());
            //初回発生日時識別
            powerfailDetailBO.setFirstGenDateFlg(eBilTeidenBo.getSyoTKeihoHatDtSbt());
            //初回発生確認フラグ
            // CW22-0052SI 変更 開始
            //powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            if (eBilTeidenBo.getSyoTKeihoHatKakuDt() == null) {
                powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            } else {
                powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
            }
            // CW22-0052SI 変更 終了
            //初回復旧警報ID
            if (eBilTeidenBo.getTidenNum() == 1) {
                //初回であれば
                powerfailDetailBO.setFirstRestId(group.getKeihoId());
            } else {
                //2回目以降であれば
                powerfailDetailBO.setFirstRestId(eBilTeidenBo.getSyoTKeihoFukId());
            }
            //初回復旧確認フラグ
            // CW22-0052SI 変更 開始
            //powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            if (eBilTeidenBo.getSyoTKeihoFukKakuDt() == null) {
                powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            } else {
                powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
            }
            // CW22-0052SI 変更 終了
            //停電回数
            powerfailDetailBO.setTeidenNum(eBilTeidenBo.getTidenNum());
            //最新発生警報ID
            powerfailDetailBO.setLatestGenId(eBilTeidenBo.getSaiTKeihoHatId());
            //最新発生日時
            powerfailDetailBO.setLatestGenDate(eBilTeidenBo.getSaiTKeihoHatDt());
            //最新発生日時識別
            powerfailDetailBO.setLatestGenDateFlg(eBilTeidenBo.getSaiTKeihoHatDtSbt());
            // CW22-0052SI 変更 開始
            //最新発生確認フラグ
            //powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            if (eBilTeidenBo.getSaiTKeihoHatKakuDt() == null) {
                powerfailDetailBO.setLatestGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
            } else {
                powerfailDetailBO.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);
            }
            // CW22-0052SI 変更 終了
            //最新復旧警報ID
            powerfailDetailBO.setLatestRestId(group.getKeihoId());
            //最新復旧日時
            powerfailDetailBO.setLatestRestDate(group.getTourokuMdt());
            //最新復旧日時識別
            powerfailDetailBO.setLatestRestDateFlg(alarmInfoGroup.getKeihodtSbt().getValue());
            //最新復旧確認フラグ
            powerfailDetailBO.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //累積経過秒
            long ruiSec = eBilTeidenBo.getTotalSec();
            //累積経過秒の算出
            //LONG型からINT型へとキャストしているが、これはgetTime（LONG型）の計算があるため
            ruiSec = ruiSec + (group.getTourokuMdt().getTime() / 1000
                    - eBilTeidenBo.getSaiTKeihoHatDt().getTime() / 1000);
                //最大値の確認
            if (99999999 <= ruiSec) {
                ruiSec = 99999999;
            // CW22-0052SI 追加 開始
            //}
            //最小値の確認
            } else if (0 > ruiSec) {
                ruiSec = 0;
            }
            // CW22-0052SI 追加 終了
            powerfailDetailBO.setTotalSec((int)ruiSec);
            //累積日時識別
            if (eBilTeidenBo.getTotalDtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                if (MHH.isDebug()) {
                    MHH.debug("累積日時識別は初期です。Enのデータをセットします");
                }
                powerfailDetailBO.setTotalDtSbt(eBilTeidenBo.getTotalDtSbt());
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("累積日時識別は変化です。電文のデータをセットします");
                }
                powerfailDetailBO.setTotalDtSbt(alarmInfoGroup.getKeihodtSbt().getValue());

            }

        } else if (genRestFlg == NOTHAT_RES) {    //復旧警報から停電管理を行う場合の処理

            //初回発生警報ＩＤ
            powerfailDetailBO.setFirstGenId(group.getHAKeihoId());
            //初回発生日時
            powerfailDetailBO.setFirstGenDate(group.getTourokuMdt());
            //初回発生日時識別
            // CW22-0052SI 変更 開始
            //powerfailDetailBO.setFirstGenDateFlg(MikakuFlgConstants.NOT_CONFIRMED);
            powerfailDetailBO.setFirstGenDateFlg(KeihoDtSbtFlgConstants.INIT_INFO);
            // CW22-0052SI 変更 終了
            //初回発生確認フラグ
            powerfailDetailBO.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
            //初回復旧警報ＩＤ
            powerfailDetailBO.setFirstRestId(group.getKeihoId());
            //初回復旧確認フラグ
            powerfailDetailBO.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //停電回数
            powerfailDetailBO.setTeidenNum(ONE);
            //最新発生警報ID
            powerfailDetailBO.setLatestGenId(group.getHAKeihoId());
            //最新発生日時
            powerfailDetailBO.setLatestGenDate(group.getTourokuMdt());
            //最新発生日時識別
            // CW22-0052SI 変更 開始
            //powerfailDetailBO.setLatestGenDateFlg(MikakuFlgConstants.NOT_CONFIRMED);
            powerfailDetailBO.setLatestGenDateFlg(KeihoDtSbtFlgConstants.INIT_INFO);
            // CW22-0052SI 変更 終了
            //最新発生確認フラグ
            powerfailDetailBO.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);
            //最新復旧警報ID
            powerfailDetailBO.setLatestRestId(group.getKeihoId());
            //最新復旧日時
            powerfailDetailBO.setLatestRestDate(group.getTourokuMdt());
            // CW22-0052SI 変更 開始
            //最新復旧日時識別
            //powerfailDetailBO.setLatestRestDateFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //累積経過秒
            //powerfailDetailBO.setTotalSec(MikakuFlgConstants.NOT_CONFIRMED);
            //累積日時識別
            //powerfailDetailBO.setTotalDtSbt(MikakuFlgConstants.NOT_CONFIRMED);
            //最新復旧確認フラグ
            //powerfailDetailBO.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            //最新復旧日時識別
            powerfailDetailBO.setLatestRestDateFlg(alarmInfoGroup.getKeihodtSbt().getValue());
            //累積経過秒
            powerfailDetailBO.setTotalSec(ZERO);
            //累積日時識別
            powerfailDetailBO.setTotalDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);
            //最新復旧確認フラグ
            powerfailDetailBO.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
            // CW22-0052SI 変更 終了

        }

        // v3_2-365 追加開始
        // 停電ビル特異情報有無情報を取得
        PowerFailBilSpecialInfoSrchDAO powerFailBilSpecialInfoSrchDAO  =
            new PowerFailBilSpecialInfoSrchDAO(null);

        ArrayList bilPowerFailSpecialList = new ArrayList();
        try {
            // 停電ビル特異情報有無情報件数取得
            bilPowerFailSpecialList = (ArrayList)powerFailBilSpecialInfoSrchDAO.select(conn, alarmInfoGroup);
        } catch (SQLException sqlEx) {
              throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 停電ビル特異情報有無情報設定
        if (((Integer)bilPowerFailSpecialList.get(0)).intValue() > 0) {
            powerfailDetailBO.setTokuInfoFlg(TokuiFlgConstants.FLG_ON);
        } else {
            powerfailDetailBO.setTokuInfoFlg(TokuiFlgConstants.FLG_OFF);
        }
        // v3_2-365 追加終了
        //ビル停電管理詳細情報をaddする
        alarmDetaillist.add(powerfailDetailBO);
        //boのリスト部へaddする
        bo.setDetailList(alarmDetaillist);

        if (MHH.isDebug()) {
            MHH.debug("電文作成終了");
            MHH.debug("作成電文：" + bo);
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
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     */
    public static void writeErrorLogMsg(String functionName) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setUserId(FunctionConstants.INFO_POWERFAILMANAGE_ID);
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();

    }

}


/*
 * $Log: PowerfailManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.11  2007/03/08 12:11:46  a-ookubo
 * SI修正(CW22-0137SI)
 *
 * Revision 1.10  2007/03/06 08:46:51  a-ookubo
 * SI修正（CW22-0052SI）
 *
 * Revision 1.9  2007/02/28 17:50:17  s-ohu
 * SI修正（CW22-0052SI）
 *
 * Revision 1.8  2007/02/28 15:12:13  s-ohu
 * SI修正（CW22-0052SI）
 *
 * Revision 1.7  2007/02/28 14:20:05  s-ohu
 * SI修正（CW22-0052SI）
 *
 * Revision 1.6  2007/02/28 12:30:27  s-tanaka
 * SI修正(CW22-0052SI)
 *
 * Revision 1.2  2007/02/26 05:45:46  a-ookubo
 * UT Complete(停電)
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */
