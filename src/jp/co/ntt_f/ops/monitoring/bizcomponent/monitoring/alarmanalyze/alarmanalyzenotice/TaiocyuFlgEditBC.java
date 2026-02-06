package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//v2_2-18削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComSupportBasicSearch;
//v2_2-18削除終了
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
// CWK2-0112MA 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//v2_2-18追加開始
import java.util.List;
import java.math.BigDecimal;
//v2_2-18追加終了

/**
 * <p>[概 要] 対応中フラグ編集処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <P>[履 歴] 2006/08/28 CWK2-0112 MA 対応。</p>
 * <P>[履 歴] 2007/01/31 v2_2-18 変更
 * <P>[履 歴] 2007/02/20 v2_2-18 変更</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2006/08/28 広瀬 直之 CWK2-0112MA 対応
 * @author 2007/01/31 田中 壮一 v2_2-18 変更
 * @author 2007/02/20 方 頴慧 v2_2-18 変更
 */
public final class TaiocyuFlgEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiocyuFlgEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TaiocyuFlgEditBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応中フラグ編集処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TaiocyuFlgEditBC(BusinessComponentContext context) {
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
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報情報を受取ります。
        AbstractEditAlarmInfoGroup recvAlarmInfoBO
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        if (MHH.isDebug()) {
            MHH.debug("対応中フラグ編集処理受信電文：" + recvAlarmInfoBO.toString());
        }

        // 警報情報を取得
        AbstractAlarmInfoGroup alarmInfoGroup = recvAlarmInfoBO.getAlarmInfoGroup();

        //v2_2-18変更開始
        //
        //// 対応基本の存在チェックフラグ
        //boolean taiouFlg = false;
        //
        //try {
        //    // 対応基本の存在チェック
        //    taiouFlg = SComSupportBasicSearch.chkTaiouId(conn,
        //            alarmInfoGroup.getSotiId().toString(),
        //            recvAlarmInfoBO.getTourokuMdt(),
        //            alarmInfoGroup.getBillId().toString(),
        //            alarmInfoGroup.getKeihouSbtCd().getValue());
        //
        //} catch (SQLException e) {
        //    throw new BusinessComponentException(e.getMessage(), e);
        //}
        //
        //if (MHH.isDebug()) {
        //    MHH.debug("対応基本存在チェック判定：" + taiouFlg);
        //}
        //
        //// 対応基本ＩＤが存在する場合
        //if (taiouFlg) {
        //    // 対応中フラグを「対応中」に編集
        //    recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_SUPPORT);
        //// 対応基本ＩＤが存在しない場合
        //} else {
        //    // CWK2-0112MA 修正開始
        //    if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
        //        recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);
        //    } else {
        //        // 対応前チェック
        //        if (chkTaiouBefore(recvAlarmInfoBO)) {
        //            // 対応中フラグを「対応前」に編集
        //            recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);
        //        } else {
        //            // 対応中フラグを「対応中」に編集
        //            recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_SUPPORT);
        //        }
        //    }
        //    // CWK2-0112MA 修正終了
        //}
        //
        // *発生・復旧フラグ＝「発生」
        if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {

            // *警報種別ＣＤ＝「停電」の場合
            if (alarmInfoGroup.getKeihouSbtCd().isPowerfail()) {

                // 対応前チェック（停電の場合）
                //if (chkTaiouBeforePower(recvAlarmInfoBO)) {
                if (chkTaiouBeforePower(recvAlarmInfoBO, conn)) {

                    // 対応中フラグを「対応前」に編集
                    recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);

                } else {

                    // 対応中フラグを「対応中」に編集
                    recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_SUPPORT);

                }

            // *警報種別ＣＤ＝「停電」以外の場合
            } else {

                // 対応前チェック
                if (chkTaiouBefore(recvAlarmInfoBO, conn)) {

                    // 対応中フラグを「対応前」に編集
                    recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);

                } else {

                    // 対応中フラグを「対応中」に編集
                    recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_SUPPORT);

                }

            }

        // *発生・復旧フラグ＝「復旧」
        } else {

            // 対応基本存在チェック

            // 検索条件用ＢＯ
            TaiocyuSelectBO selectBo = new TaiocyuSelectBO();

            // 検索ＤＡＯオブジェクト生成
            TaiocyuTaiouCountDAO taiocyuTaiouCountDAO = new TaiocyuTaiouCountDAO();

            // 検索条件設定(発生中警報ID)
            selectBo.setKeihoId(recvAlarmInfoBO.getHAKeihoId());

            long cnt = 0L;

            try {
                // 対応基本Ｅｎ検索ＤＡＯ呼出し
                List list = (List) taiocyuTaiouCountDAO.select(conn, selectBo);

                cnt = ((BigDecimal)list.get(0)).longValue();

            } catch (SQLException e) {
              throw new BusinessComponentException(e.getMessage(), e);
            }

            if (cnt > 0) {

                // 対応基本に存在する→対応中フラグを「対応中」に編集
                recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_SUPPORT);

            } else {

                // 対応基本に存在しない→対応中フラグを「対応前」に編集
                recvAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);

            }

        }
        //v2_2-18変更終了


        if (MHH.isDebug()) {
            MHH.debug("対応中フラグ編集処理終了時電文：" + recvAlarmInfoBO.toString());
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

    /**
     * <p>[概 要] 停電以外の場合、対応前or対応中の判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editAlarmInfoGroup 電文
     * @param conn ＤＢコネクション情報
     * @return TRUE:対応前 FALSE:対応中
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //v2_2-18変更開始
    //private boolean chkTaiouBefore(AbstractEditAlarmInfoGroup editAlarmInfoGroup,) {
    private boolean chkTaiouBefore(AbstractEditAlarmInfoGroup editAlarmInfoGroup,
                                     DBConnection conn)
                                                  throws BusinessComponentException {
    //v2_2-18変更終了

        // 警報情報を取得
        AbstractAlarmInfoGroup alarmInfoGroup
            = editAlarmInfoGroup.getAlarmInfoGroup();

        //v2_2-18変更開始
        // 対象装置の状態チェック
        // ＲＥ試験中
        //if (editAlarmInfoGroup.getReSikenFlg() == ReSikenFlgConstants.FLAG_ON) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：ＲＥ試験中");
        //    }
        //    return true;
        //}
        //// 遠隔試験中
        //if (editAlarmInfoGroup.getEnSikenFlg() == EnsikenFlgConstants.FLG_TEST) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：遠隔試験中");
        //    }
        //    return true;
        //}
        //// 装置試験中
        //if (editAlarmInfoGroup.getSikenFlg() == SikenFlgConstants.FLAG_ON) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：装置試験中");
        //    }
        //    return true;
        //}
        //// 通信異常マスク中の通信異常警報
        //if (editAlarmInfoGroup.getTushincFlg() == TushinCFlgConstants.MASK) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：通信異常マスク中");
        //    }
        //    return true;
        //}
        //
        //// 自動対応管理フラグチェック
        //if (alarmInfoGroup.getAutoTaioFlg().isNonCorrespond()) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：自動対応管理フラグ");
        //    }
        //    return true;
        //}
        //
        //// マスク中フラグチェック
        //// 放電マスク中フラグ（マスク中、判断前）
        //if (editAlarmInfoGroup.getHoudenFlg() == HoudenFlgConstants.MASK
        //        || editAlarmInfoGroup.getHoudenFlg() == HoudenFlgConstants.BEFORE_JUDGE) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：放電マスク中フラグ");
        //    }
        //    return true;
        //}
        //// 停電マスク中フラグ（マスク中、判断前）
        //if (editAlarmInfoGroup.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_MASK
        //        || editAlarmInfoGroup.getTidenMskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：停電マスク中フラグ");
        //    }
        //    return true;
        //}
        //// 警報マスク中フラグ（マスク中）
        //if (editAlarmInfoGroup.getKeihoMskcFlg() == KeihoMskcFlgConstants.MASK) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：警報マスク中フラグ");
        //    }
        //    return true;
        //}


        // (1)警報.自動対応管理フラグ＝対応外
        if (alarmInfoGroup.getAutoTaioFlg().isNonCorrespond()) {
            if (MHH.isDebug()) {
                MHH.debug("対応前各チェック：対応前");
            }
            return true;
        }

        // (2)警報.自動対応管理フラグ＝自動対応 かつ
        //    （警報.ＲＥ試験中フラグ＝試験中
        //    　警報.遠隔試験中フラグ＝遠隔試験中
        //    　警報.装置試験中フラグ＝試験中
        //      警報.通信異常マスク中フラグ＝マスク状態
        //      警報.放電マスク中フラグ＝マスク中
        //      警報.放電マスク中フラグ＝判断前
        //      警報.停電マスク中フラグ＝マスク中
        //      警報.停電マスク中フラグ＝判断前
        //      警報.警報マスク中フラグ＝マスク中）
        if (alarmInfoGroup.getAutoTaioFlg().isAutoCorrespond()   //自動対応
         && (editAlarmInfoGroup.getReSikenFlg() == ReSikenFlgConstants.FLAG_ON
            || editAlarmInfoGroup.getEnSikenFlg() == EnsikenFlgConstants.FLG_TEST
            || editAlarmInfoGroup.getSikenFlg() == SikenFlgConstants.FLAG_ON
            || editAlarmInfoGroup.getTushincFlg() == TushinCFlgConstants.MASK
            ||  (editAlarmInfoGroup.getHoudenFlg() == HoudenFlgConstants.MASK
              || editAlarmInfoGroup.getHoudenFlg() == HoudenFlgConstants.BEFORE_JUDGE)
            ||  (editAlarmInfoGroup.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_MASK
              || editAlarmInfoGroup.getTidenMskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE)
            || editAlarmInfoGroup.getKeihoMskcFlg() == KeihoMskcFlgConstants.MASK)) {
            if (MHH.isDebug()) {
                MHH.debug("対応前各チェック：対応前");
            }
            return true;
        }

        //多発警報設定チェック
        //多発警報設定En検索条件BO
        TaiocyuSelectBO selectBo1 = new TaiocyuSelectBO();
        //多発警報設定En検索ＤＡＯ
        TaiocyuChatteringCountDAO taiocyuChatteringCountDAO =  new TaiocyuChatteringCountDAO();
        //検索条件設定
        selectBo1.setSotiId(alarmInfoGroup.getSotiId().getValue()); //装置ID
        selectBo1.setkeihouSbtCd(alarmInfoGroup.getKeihouSbtCd().getValue()); //警報種別CD
        selectBo1.setKeihoSibtCd(alarmInfoGroup.getKeihoSibtCd().getValue()); //警報識別CD
        selectBo1.setKeihoSistCd(alarmInfoGroup.getKeihoSistCd().getValue()); //警報識別詳細CD
        selectBo1.setkeihouCd(alarmInfoGroup.getKeihouCd().getValue()); //警報内容CD
        //多発警報設定Enカウント処理
        long cnt1 = 0L;
        try {
            // ＤＡＯ呼出し
            List list = (List) taiocyuChatteringCountDAO.select(conn, selectBo1);

            cnt1 = ((BigDecimal)list.get(0)).longValue();

        } catch (SQLException e) {
          throw new BusinessComponentException(e.getMessage(), e);
        }

        if (cnt1 > 0) {
            if (MHH.isDebug()) {
                MHH.debug("対応前各チェック：対応前");
            }
            return true;
        }

        // (3)新設中フラグチェック
        // 新設中試験モードフラグ：「新設中」
        if (alarmInfoGroup.getSinsetuFlg().isExist()) {

            //新設中設備 非監視状態判定かを判定します
            if (isSinsetuHikansi(editAlarmInfoGroup, conn)) {

                //新設中設備が非監視状態の場合
                if (MHH.isDebug()) {
                    MHH.debug("対応前各チェック：対応前");
                }
                return true;

            }

        }

        // 監視装置登録が「なし」の場合　　  または
        // 新設中試験モードフラグ：「新設中」以外

        //// 対応基本Ｅｎ検索処理
        //// 「対応状態ＣＤ」を取得する
        //// 対応基本Ｅｎ検索条件ＢＯ
        //TaiocyuSelectBO selectBo = new TaiocyuSelectBO();
        //
        //// 対応基本Ｅｎ検索ＤＡＯ
        //TaiocyuFlgTaiouSelectDAO taiocyuFlgTaiouSelectDAO = new TaiocyuFlgTaiouSelectDAO();
        //
        //// 検索条件設定
        //selectBo.setSotiId(alarmInfoGroup.getSotiId().getValue());
        //
        //// 検索処理実行
        //int taiouJyoutai = 0;
        //try {
        //    List dbRes = (List) taiocyuFlgTaiouSelectDAO.select(conn, selectBo);
        //
        //    if (dbRes.isEmpty()) {
        //        //レコードが存在しない場合
        //        if (MHH.isDebug()) {
        //            MHH.debug("対応前各チェック：対応前");
        //        }
        //        return true;
        //
        //    } else {
        //        taiouJyoutai = ((BigDecimal) dbRes.get(0)).intValue();
        //    }
        //
        //} catch (SQLException e) {
        //    throw new BusinessComponentException(e.getMessage(), e);
        //}
        //
        //// 対応状態＝「対応前」「対応中」の場合
        //if (taiouJyoutai == TaiouJyoutaiCdConstants.YET
        //  || taiouJyoutai == TaiouJyoutaiCdConstants.EXECUTING) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("対応前各チェック：対応前");
        //    }
        //    return true;
        //}
        //
        ////v2_2-18変更終了
        //
        //
        //if (MHH.isDebug()) {
        //    MHH.debug("対応前各チェック：対応中");
        //}
        //return false;

        //対応基本チェック処理
        //検索条件ＢＯ
        TaiocyuSelectBO selectBo = new TaiocyuSelectBO();

        //対応優先CD"2"の場合
        // 警報種別ＣＤ＝ＵＳ　かつ　（警報識別詳細ＣＤ＝保全上限しきい値
        //                     または　警報識別詳細ＣＤ＝保全下限しきい値）
        if (alarmInfoGroup.getKeihouSbtCd().isUS()
                && (alarmInfoGroup.getKeihoSistCd().isPreserveMaxThrhld() || alarmInfoGroup
                        .getKeihoSistCd().isPreserveMinThrhld())) {

            //対応基本チェック検索ＤＡＯ
            TaiocyuTaiouCheck2CountDAO taiocyuTaiouCheck2CountDAO = new TaiocyuTaiouCheck2CountDAO();

            // 検索条件設定
            selectBo.setSotiId(alarmInfoGroup.getSotiId().getValue());
            // 対応基本チェックカウント処理
            long cnt = 0L;

            try {
                // ＤＡＯ呼出し
                List list = (List) taiocyuTaiouCheck2CountDAO.select(conn, selectBo);

                cnt = ((BigDecimal)list.get(0)).longValue();

            } catch (SQLException e) {
              throw new BusinessComponentException(e.getMessage(), e);
            }
            if (cnt > 0) {

                if (MHH.isDebug()) {
                    MHH.debug("対応前各チェック：対応前");
                }
                return true;
            }

        } else {

            //対応基本チェック検索ＤＡＯ

             TaiocyuTaiouCheckCountDAO taiocyuTaiouCheckCountDAO = new TaiocyuTaiouCheckCountDAO();

            //検索条件設定
             selectBo.setSotiId(alarmInfoGroup.getSotiId().getValue());

            // 対応基本チェックカウント処理
             long cnt = 0L;

             try {
                 // ＤＡＯ呼出し
                 List list = (List) taiocyuTaiouCheckCountDAO.select(conn, selectBo);

                 cnt = ((BigDecimal)list.get(0)).longValue();

             } catch (SQLException e) {
               throw new BusinessComponentException(e.getMessage(), e);
             }
             if (cnt > 0) {

                 if (MHH.isDebug()) {
                     MHH.debug("対応前各チェック：対応前");
                 }
                 return true;
             }

        }

        if (MHH.isDebug()) {
            MHH.debug("対応前各チェック：対応中");
        }
        return false;

    }

    /**
     * <p>[概 要] 停電の場合、対応前or対応中の判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] v2_2-18追加</p>
     * @param editAlarmInfoGroup 電文
     * @param conn ＤＢコネクション情報
     * @return TRUE:対応前 FALSE:対応中
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean chkTaiouBeforePower(
            AbstractEditAlarmInfoGroup editAlarmInfoGroup, DBConnection conn)
            throws BusinessComponentException {
        // 警報情報を取得
        AbstractAlarmInfoGroup alarmInfoGroup
              = editAlarmInfoGroup.getAlarmInfoGroup();

        // (1)警報.自動対応管理フラグ＝対応外
        if (alarmInfoGroup.getAutoTaioFlg().isNonCorrespond()) {
            if (MHH.isDebug()) {
                MHH.debug("対応前各チェック：対応前");
            }
            return true;
        }

        // (2)警報.自動対応管理フラグ＝自動対応 かつ
        //    （警報.ＲＥ試験中フラグ＝試験中　または
        //    　警報.遠隔試験中フラグ＝遠隔試験中　または
        //    　警報.装置試験中フラグ＝試験中）
        if (alarmInfoGroup.getAutoTaioFlg().isAutoCorrespond()   //自動対応
         && (editAlarmInfoGroup.getReSikenFlg() == ReSikenFlgConstants.FLAG_ON
            || editAlarmInfoGroup.getEnSikenFlg() == EnsikenFlgConstants.FLG_TEST
            || editAlarmInfoGroup.getSikenFlg() == SikenFlgConstants.FLAG_ON)) {
            if (MHH.isDebug()) {
                MHH.debug("対応前各チェック：対応前");
            }
            return true;
        }

        //ビル停電管理検索条件ＢＯ
        TaiocyuSelectBO selectBo = new TaiocyuSelectBO();

        //ビル停電管理検索ＤＡＯ
        TaiocyuBilTeidenMngCountDAO taiocyuBilTeidenMngCountDAO =
                                       new TaiocyuBilTeidenMngCountDAO();

        // 検索条件設定
        selectBo.setBillId(alarmInfoGroup.getBillId().getValue()); //ビルID
        selectBo.setSotiId(alarmInfoGroup.getSotiId().getValue()); //監視装置ID

        // ビル停電管理Ｅｎカウント処理
        long cnt = 0L;

        try {
            // ＤＡＯ呼出し
            List list = (List) taiocyuBilTeidenMngCountDAO.select(conn, selectBo);

            cnt = ((BigDecimal)list.get(0)).longValue();

        } catch (SQLException e) {
          throw new BusinessComponentException(e.getMessage(), e);
        }
        if (cnt > 0) {

            if (MHH.isDebug()) {
                MHH.debug("対応前各チェック：対応前");
            }
            return true;
        }

        // 上記条件以外はすべて「対応中」
        if (MHH.isDebug()) {
            MHH.debug("対応前各チェック：対応中");
        }
        return false;
    }

    /**
     * <p>[概 要] 新設中設備の非監視状態判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] v2_2-18追加</p>
     * @param editAlarmInfoGroup 電文
     * @param conn ＤＢコネクション情報
     * @return TRUE:非監視  FALSE:監視中
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean isSinsetuHikansi(
            AbstractEditAlarmInfoGroup editAlarmInfoGroup, DBConnection conn)
                                            throws BusinessComponentException {

        // 警報情報を取得
        AbstractAlarmInfoGroup alarmInfoGroup
            = editAlarmInfoGroup.getAlarmInfoGroup();

        try {

            // 新設中設備監視設定Ｅｎ検索条件ＢＯ
            TaiocyuSelectBO selectBo1 = new TaiocyuSelectBO();

            // 新設中設備監視設定Ｅｎ検索ＤＡＯ
            TaiocyuSinsetuKansis22CountDAO taiocyuSinsetuKansis22CountDAO =
                                           new TaiocyuSinsetuKansis22CountDAO();

            // 検索条件設定
            selectBo1.setSotiId(alarmInfoGroup.getSotiId().getValue());

            // 新設中設備監視設定Ｅｎカウント件数
            long cnt1 = 0L;

            // 監視対象の設備か判定する
            List list1 = (List) taiocyuSinsetuKansis22CountDAO.select(conn, selectBo1);

            cnt1 = ((BigDecimal)list1.get(0)).longValue();

            // 「非監視」の場合
            if (cnt1 > 0) {

                // サービスセンタ検索条件ＢＯ
                TaiocyuSelectBO selectBo2 = new TaiocyuSelectBO();

                // サービスセンタ検索ＤＡＯ
                TaiocyuScCountDAO taiocyuScCountDAO =
                                               new TaiocyuScCountDAO();

                // 検索条件設定
                selectBo2.setScRid(alarmInfoGroup.getScRid().getValue());  //サービスセンタ履歴ID

                // サービスセンタカウント件数
                long cnt2 = 0L;

                // 業拡監視されているＳＣか判定する
                List list2 = (List) taiocyuScCountDAO.select(conn, selectBo2);

                cnt2 = ((BigDecimal)list2.get(0)).longValue();

                // 「非監視」の場合
                if (cnt2 > 0) {

                    //資産管理会社検索条件ＢＯ
                    TaiocyuSelectBO selectBo3 = new TaiocyuSelectBO();

                    //資産管理会社検索ＤＡＯ
                    TaiocyuSisnKaiCountDAO taiocyuSisnKaiCountDAO =
                                                   new TaiocyuSisnKaiCountDAO();

                    // 検索条件設定
                    selectBo3.setSisnkaiRid(alarmInfoGroup.getSisnkaiSoRid().getValue()); //資産管理会社履歴ID

                    // 資産管理会社カウント件数
                    long cnt3 = 0L;

                    // 業拡設備か判定する
                    List list3 = (List) taiocyuSisnKaiCountDAO.select(conn, selectBo3);

                    cnt3 = ((BigDecimal)list3.get(0)).longValue();

                    // 業拡対象外の場合
                    if (cnt3 > 0) {

                        if (MHH.isDebug()) {
                            MHH.debug("監視状態チェック：非監視");
                        }
                        return true;
                    }

                }

            }

            //対象設定用新設中設備監視設定検索条件ＢＯ
            TaiocyuSelectBO selectBo4 = new TaiocyuSelectBO();

            //対象設定用新設中設備監視設定検索ＤＡＯ
            TaiocyuTsSinSetKans22CountDAO taiocyuTsSinSetKans22CountDAO =
                                           new TaiocyuTsSinSetKans22CountDAO();

            // 検索条件設定
            selectBo4.setBillId(alarmInfoGroup.getBillId().getValue()); //ビルID
            selectBo4.setSisnkaiCd(alarmInfoGroup.getSisnkaiSoCd().getValue()); //資産管理会社CD
            selectBo4.setSotiId(alarmInfoGroup.getSotiId().getValue()); //監視装置ID

            // 対象設定用新設中設備監視設定カウント処理
            long cnt4 = 0L;

            // お客様監視端末チェック
            List list4 = (List) taiocyuTsSinSetKans22CountDAO.select(conn, selectBo4);

            cnt4 = ((BigDecimal)list4.get(0)).longValue();

            if (cnt4 > 0) {

                if (MHH.isDebug()) {
                    MHH.debug("監視状態チェック：非監視");
                }
                return true;
            }


        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("監視状態チェック：監視中");
        }
        return false;

    }

}

/*
 * $Log: TaiocyuFlgEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
