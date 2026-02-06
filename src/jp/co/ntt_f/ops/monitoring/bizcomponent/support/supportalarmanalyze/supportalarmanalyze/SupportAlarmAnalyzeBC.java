package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
//v2_2-23 追加
import jp.co.ntt_f.ops.common.constants.AutoTaioFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
//v2_2-23 追加
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応警報分析機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 監視装置から通知された警報情報を分析する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/20 CWK2-0089SI3 リソース改善対応。
 *            2006/03/15 CWK2-0001SP 対応。
 *            2006/04/19 CWK2-0257PT 対応。
 *            2006/05/09 CWK2-0018SP,CWK2-171SI4,CWK2-0242SI4 対応。
 *            2006/05/26 CWK2-0012PT2 対応。
 *            2006/05/26 CWK2-0161SP 対応。
 *            2006/07/11 CWK2-0287PT2 対応。
 *            2006/12/27 v2_2-20,v2_2-23,v2_2-25 対応。
 *            2008/03/22 CW32-0384 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/02/20 内海 淳 CWK2-0089SI3 リソース改善対応
 * @author 2006/03/15 内海 淳 CWK2-0001SP 対応
 * @author 2006/04/19 内海 淳 CWK2-0257PT 対応
 * @author 2006/05/09 藤本 勇人 CWK2-0018SP,CWK2-171SI4,CWK2-0242SI4 対応
 * @author 2006/05/26 藤本 勇人 CWK2-0012PT2 対応
 * @author 2006/06/29 藤本 勇人 CWK2-0161SP  対応
 * @author 2006/07/11 内海 淳 CWK2-0287PT2 対応
 * @author 2006/12/27 寺下 真理子 v2_2-20,v2_2-23,v2_2-25 対応
 * @author 2008/03/22 山田 直樹 CW32-0384 SIバグ修正
 */
public class SupportAlarmAnalyzeBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportAlarmAnalyzeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応警報分析機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SupportAlarmAnalyzeBC.class);

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * システム異常ログのメッセージID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * 結果か０です。
     */
    private static final String ZERO = "0";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "SupportAlarmAnalyzeBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportAlarmAnalyzeBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SupportAlarmAnalyzeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws
                BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // 監視側警報分析機能から起動される。
            EditInfoAlarmBO editBo = (EditInfoAlarmBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // CW32-0384 SI 追加開始
            // 停電警報以外(警報種別CD != 4)の場合、警報のマスク判定を実施する。
            if ((editBo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE)) {
                //警報マスク中,停電マスク中,放電マスク中,通信異常警報マスク中
                if (KeihoMskcFlgConstants.NOMAL == editBo.getKeihoMskcFlg()
                        && TidenMskcFlgConstants.FLG_GENERAL == editBo.getTidenmskcFlg()
                        && HoudenFlgConstants.GENERAL == editBo.getHoudenFlg()
                        && TushinCFlgConstants.NORMAL == editBo.getTushincFlg()) {
                    editBo.setAlarmAnalyzeFlg(true);
                } else {
                    editBo.setAlarmAnalyzeFlg(false);
                }

                if (MHH.isDebug()) {
                    MHH.debug("【AlarmAnalyzeFlg:" + editBo.getAlarmAnalyzeFlg() + "】");
                    MHH.debug("【KeihoMskcFlg:" + editBo.getKeihoMskcFlg()
                            + ",TidenmskcFlg:" + editBo.getTidenmskcFlg()
                            + ",HoudenFlg:" + editBo.getHoudenFlg()
                            + ",TushincFlg:" + editBo.getTushincFlg() + "】");
                }
            }
            //  CW32-0384 SI 追加終了


            //v2_2-23 追加開始
            //停電管理対象であるかの判定を行います。
            //停電警報(警報種別CD = 4)かつ対応自動発行が対象の場合、
            if (editBo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE
                    && (editBo.getAlarmAnalyzeFlg()
                            && editBo.getAutoTaioFlg() == AutoTaioFlgConstants.AUTO_SUPPORT)) {
                //停電管理されている場合、
                if (checkBilTidentidenManege(context, conn, editBo)) {
                    //対応自動発行を対象外(自動対応管理フラグ=0)にする。
                    editBo.setAutoTaioFlg(AutoTaioFlgConstants.SUPPORT_OFF);
                }
            }
            //v2_2-23 追加終了

            //v2_2-25 追加開始
            //停電・停電以外にかかわらず、自動配信抑止対象ビルからの警報であるか判定します。
            //自動配信が対象の場合、
            if (editBo.getAlarmAnalyzeFlg() && editBo.getAutoDelivFlg() == AutoDevFlg.TARGET.getValue()) {
                //自動配信抑止対象ビルからの警報である場合、
                if (checkAutoPublishYokusi(context, conn, editBo)) {
                    //自動配信を対象外(自動配信フラグ=0)にする。
                    editBo.setAutoDelivFlg(AutoDevFlg.NONTARGET.getValue());
                }
            }
            //v2_2-25 追加終了
            // 配信側警報情報パラメータ中に０が設定されていた場合は自動試験中判定処理を実施する
            
            //v2_2-23 修正開始
            //// 警報分析結果フラグTRUEの場合のみ実施する。
            //if (editBo.getAlarmAnalyzeFlg()) {
            
            //対応自動発行又は自動配信が対象の場合のみ実行する。
            if (editBo.getAlarmAnalyzeFlg() 
                    && (editBo.getAutoDelivFlg() == AutoDevFlg.TARGET.getValue() 
                            || editBo.getAutoTaioFlg() == AutoTaioFlgConstants.AUTO_SUPPORT)) {
            //v2_2-23 修正終了

                if (editBo.getEnsikenFlg() == EnsikenFlgConstants.FLG_TEST
                        || editBo.getSikenFlg() == SikenFlgConstants.FLAG_ON
                        || editBo.getResikenFlg() == ReSikenFlgConstants.FLAG_ON) {

                    if (MHH.isDebug()) {
                        MHH.debug("自動試験中判定処理を実施する。" + editBo.getResikenFlg());
                    }

                    // 自動試験中判定処理を実施する
                    if (!jidoTest(context, conn, editBo)) {
                        if (MHH.isDebug()) {
                            MHH.debug("装置試験中のため、処理を中断します。");
                        }
                          //警報分析結果フラグFALSE
                          editBo.setAlarmAnalyzeFlg(false);
                    }
                }

            }

            //CWK2-0171SI4 追加開始

            //v2_2-23 修正開始
            //// 多発警報情報判定を実施する
            //if (editBo.getAlarmAnalyzeFlg()) {

            //停電警報以外(警報種別CD != 4)の場合、多発警報情報判定を実施する。
            if ((editBo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE)
                    && (editBo.getAlarmAnalyzeFlg() 
                            && (editBo.getAutoDelivFlg() == AutoDevFlg.TARGET.getValue() 
                                    || editBo.getAutoTaioFlg() == AutoTaioFlgConstants.AUTO_SUPPORT))) {
            //v2_2-23 修正終了

                // 監視対象の端末にてマスクされた多発警報の場合
                // 警報分析対象外とする
                editBo.setAlarmAnalyzeFlg(!taHatuKeihoInfo(context, conn, editBo));

            }

            //v2_2-20 修正開始
            //// 新設中設備確認判定を実施する
            //if (editBo.getAlarmAnalyzeFlg()) {

            //停電警報以外(警報種別CD != 4)の場合、新設中設備確認判定を実施する。
            if (editBo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE
                    && (editBo.getAlarmAnalyzeFlg() 
                            && (editBo.getAutoDelivFlg() == AutoDevFlg.TARGET.getValue() 
                                    || editBo.getAutoTaioFlg() == AutoTaioFlgConstants.AUTO_SUPPORT))) {

                //// 新設中試験モードフラグがオンであり、新設中確認情報が存在しない場合
                //// 警報分析対象外とする
                //if (editBo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON
                //        && !sinsetuSetubi(context, conn, editBo)) {
                //    editBo.setAlarmAnalyzeFlg(false);
                //}

                // 新設中試験モードフラグがオンであり、新設中確認情報が存在する場合                
                // 警報分析対象外とする
                if (editBo.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON
                        && sinsetuSetubi(context, conn, editBo)) {
                    editBo.setAlarmAnalyzeFlg(false);
                }
            }
            //v2_2-20 修正終了

            // 対応基本IDの存在チェックを行う
            editBo.setTaiouId(getTaiouID(editBo, conn));

            //CWK2-0171SI4 追加終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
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
     * <p>[概 要] 自動試験中判定処理を実施する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException  データベース異常場合
     */
    private boolean jidoTest(BusinessComponentContext context, DBConnection conn,
                EditInfoAlarmBO bo) throws SQLException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, "自動試験中判定処理");

        // 自動試験中判定処理を実施する
        // 判定処理の結果を格納
        boolean flg = true;
        // 条件を設定
        AutoTestJudgeBO autoBo = new AutoTestJudgeBO();
        autoBo.setSotiId(bo.getSotiId());

        // ビジネスオブジェクトの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, autoBo);
        AutoTestJudgeDAO autoDAO = new AutoTestJudgeDAO();
        ArrayList result = (ArrayList)autoDAO.select(conn, autoBo);
        // １件でも存在する場合は監視責任のあるもの => true
        AutoTestJudgeBO autoBo1 = (AutoTestJudgeBO)result.get(0);

        if (autoBo1.getKensakukeka().equals(ZERO)) {
            flg = false;
        }
        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, "自動試験中判定処理");
        return flg;
    }

    /**
     * <p>[概 要] 多発警報情報取得処理を実施する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    private boolean taHatuKeihoInfo(BusinessComponentContext context,
                DBConnection conn, EditInfoAlarmBO bo) throws SQLException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, "多発警報情報取得処理");

        // 多発警報情報取得処理を実施
        // 判定処理の結果を格納
        boolean flg = true;
        // 条件を設定
        ManyAlarmJudgeBO manyBo = new ManyAlarmJudgeBO();
        //CWK2-0018SP 修正開始
        //manyBo.setKeihoId(bo.getMacroKeihoId());
        manyBo.setKeihoId(Long.toString(bo.getKeihoId()));
        //CWK2-0018SP 修正終了
        manyBo.setSotiId(bo.getSotiId());
        //CWK2-0018SP 修正開始
        //if (bo.getKeihousbtCd() != null) {
        //    manyBo.setKeihoSbtCd(Integer.parseInt(bo.getKeihousbtCd()));
        //} else {
        //    manyBo.setKeihoSbtCd(NullValueConstants.INT_NULL);
        //}
        manyBo.setKeihoSbtCd(bo.getKeihousbtCd());
        //CWK2-0161SP 修正開始
        manyBo.setKeihoSibtCd(bo.getKeihoSibtCd());
        manyBo.setKeihoSistCd(bo.getKeihoSistCd());
        manyBo.setKeihouCd(bo.getKeihouCd());
        //CWK2-0161SP 修正終了
        //CWK2-0018SP 修正終了

        // ビジネスオブジェクトの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, manyBo);
        ManyAlarmJudgeDAO manyDAO = new ManyAlarmJudgeDAO();
        ArrayList result = (ArrayList)manyDAO.select(conn, manyBo);
        // １件でも存在する場合は監視責任のあるもの => true
        ManyAlarmJudgeBO manyBo1 = (ManyAlarmJudgeBO)result.get(0);

        if (manyBo1.getKensakukeka().equals(ZERO)) {
            flg = false;
        }
        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, "多発警報情報取得処理");
        return flg;
    }

    /**
     * <p>[概 要] 新設中設備確認処理を実施する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    //CWK2-0001SP 修正開始
    //public boolean sinsetuSetubi(BusinessComponentContext context,
    //            DBConnection conn, EditInfoAlarmBO bo) throws SQLException {
    private boolean sinsetuSetubi(BusinessComponentContext context,
                DBConnection conn, EditInfoAlarmBO bo) throws SQLException {
    //CWK2-0001SP 修正終了

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, "新設中設備確認処理");

        // 新設中設備確認処理を実施
        // 判定処理の結果を格納
        boolean flg = true;
        // 条件を設定
        NewEquipAnalyzeBO newBo = new NewEquipAnalyzeBO();
        newBo.setSotiId(bo.getSotiId());
        //CWK2-0287PT2 追加開始
        newBo.setScRid(bo.getScRid());
        newBo.setSisnkaiRid(bo.getSisnkaiSoRid());
        newBo.setSisnkaiCd(bo.getSisnkaiSoCd());
        newBo.setBillId(bo.getBillId());
        //CWK2-0287PT2 追加終了

        // ビジネスオブジェクトの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, newBo);
        NewEquipJudgeDAO newDAO = new NewEquipJudgeDAO();
        ArrayList result = (ArrayList)newDAO.select(conn, newBo);
        //v2-2_20 修正開始
        //// １件でも存在する場合は監視責任のあるもの => true
        // １件でも存在する場合は監視責任がない
        //v2-2_20 修正開始
        NewEquipAnalyzeBO newBo1 = (NewEquipAnalyzeBO)result.get(0);

        if (newBo1.getKensakukeka().equals(ZERO)) {
            flg = false;
        }
        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, "新設中設備確認処理");
        return flg;
    }

    /**
     * <p>[概 要] 対応ＩＤ取得処理を実施する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editBo ビジネスオブジェクト
     * @param conn DBConnection オブジェクト
     * @return 対応ＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    //CWK2-0001SP 修正開始
    //public long getTaiouID(EditInfoAlarmBO editBo, DBConnection conn) throws SQLException {
    private long getTaiouID(EditInfoAlarmBO editBo, DBConnection conn) throws SQLException {
    //CWK2-0001SP 修正終了

        // リクエストBO
        //CWK2-0018SP 修正開始
        //SComSupportBasicEntryBO reqBo = new SComSupportBasicEntryBO(editBo);
        //
        //reqBo.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
        //reqBo.setJohosbtCd(JohosbtCdConstants.ALARM);
        ////CWK2-0018SP 修正開始
        ////reqBo.setKeihousbtCd(Integer.parseInt(editBo.getKeihousbtCd()));
        //reqBo.setKeihousbtCd(editBo.getKeihousbtCd());
        ////CWK2-0018SP 修正終了
        //reqBo.setHatuDt(editBo.getTime());
        //reqBo.setBillId(editBo.getBillId());
        //reqBo.setSotiId(editBo.getSotiId());
        // 対応優先CDを設定する
        setTaiouYusenCd(editBo);
        //CWK2-0018SP 修正終了

        // 対応基本TBLのレコード存在チェックを行うDAO
        SupportBasicSearchDAO selDao = new SupportBasicSearchDAO();

        // 対応基本のレコード存在チェックを行います。
        // チェック結果（存在する場合、値は対応基本ID となります。）
        //CWK2-0171SI4 修正開始
        //List chkRslt = (ArrayList)selDao.select(conn, reqBo);
        List chkRslt = (ArrayList)selDao.select(conn, editBo);
        //CWK2-0171SI4 修正終了

        if (chkRslt != null) {

            // 対応基本IDを取得し、BOへ設定します。
            HashMap rs = (HashMap)chkRslt.get(0);

            // 対応情報ID設定処理
            long lngTaiouID = Long.parseLong(String.valueOf(rs.get("A_TAIOU_ID")));
            //CWK2-0018SP 修正開始
            //editBo.setTaiouId(Long.toString(lngTaiouID));
            editBo.setTaiouId(lngTaiouID);
            //CWK2-0018SP 修正終了
            if (MHH.isDebug()) {
                MHH.debug("# 対応基本ID = " + lngTaiouID);
            }

            return lngTaiouID;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("# 対応基本ID = null");
            }
            return NullValueConstants.LONG_NULL;
        }
    }

//  CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 対応優先ＣＤの設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo リクエストBO
     */
    private void setTaiouYusenCd(EditInfoAlarmBO reqBo) {

        // 対応優先CDで一般（初期値）を表します
        if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                && (reqBo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX
                    || reqBo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MIN)) {
            // 保全（保全ＵＳしきい値警報の時）を表します。
            reqBo.setTaiouYusenCd(TaiouYusenCdConstants.PRESERVATION);
        } else if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ
                || reqBo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
            // 重要（停電警報、ＳＭＪ）を表します。
            reqBo.setTaiouYusenCd(TaiouYusenCdConstants.IMPORTANT);
        } else {
            // 一般を表します。
            reqBo.setTaiouYusenCd(TaiouYusenCdConstants.GENERAL);
        }
    }
//  CWK2-0018SP 追加終了

    /**
     * <p>[概 要] ビル停電管理判定処理を実施する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-23追加</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     * @return 検索結果(停電管理されている場合：true)
     */
    private boolean checkBilTidentidenManege(BusinessComponentContext context,
                DBConnection conn, EditInfoAlarmBO bo) throws SQLException {
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, "ビル停電管理判定");

        // ビル停電管理判定処理を実施
        // 判定処理の結果を格納
        //v2_2-18 修正開始
        //boolean flg = true;
        boolean flg = false;
        //v2_2-18 修正終了
        // パラメータ(ビルID)を設定
        BilPowerfailManageBO bilBo = new BilPowerfailManageBO();
        bilBo.setBillId(bo.getBillId());
        //v2_2-18 削除開始
        //bilBo.setKeihoId(bo.getKeihoId());
        //v2_2-18 削除終了

        // ビジネスオブジェクトの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, bilBo);
        BilPowerfailManageDAO bilDAO = new BilPowerfailManageDAO();
        ArrayList result = (ArrayList)bilDAO.select(conn, bilBo);

        //v2_2-18 修正開始
        //BilPowerfailManageBO autoBo1 = (BilPowerfailManageBO)result.get(0);

        ////停電管理されていない(ビル停電管理判定で1件も存在しない)場合、
        //if (autoBo1.getKensakukeka().equals(ZERO)) {
        //    flg = false;
        //}
        
        //停電管理されている(ビル停電管理判定でデータが存在する
        //かつ最初のレコードの初回発生警報IDが警報IDと異なる)場合、
        if (!result.isEmpty()) {
            BilPowerfailManageBO autoBo1 = (BilPowerfailManageBO)result.get(0);
            
            if (autoBo1.getSyoTkeihoHatId() != bo.getKeihoId()) {
                flg = true;
            }
        }
        //v2_2-18 修正終了
        
        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, "ビル停電管理判定");
        return flg;
    }

    /**
     * <p>[概 要] 自動配信抑止判定処理を実施する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-25追加</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果(自動配信抑止対象ビルからの警報である場合：true)
     */
    private boolean checkAutoPublishYokusi(BusinessComponentContext context,
                DBConnection conn, EditInfoAlarmBO bo) {
        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, "自動配信抑止判定処理");

        // 自動配信抑止判定処理を実施
        // 判定処理の結果を格納
        boolean flg = true;
        // 条件を設定
        AutoPublishDeterBO autoBo = new AutoPublishDeterBO();
        autoBo.setBillId(bo.getBillId());

        // ビジネスオブジェクトの格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, autoBo);
        AutoPublishDeterDAO autoDAO = new AutoPublishDeterDAO();
        ArrayList result = (ArrayList)autoDAO.select(conn, autoBo);

        if (result.isEmpty()) {
            return false;
        }
        
        AutoPublishDeterBO autoBo1 = (AutoPublishDeterBO)result.get(0);

        //自動配信抑止対象ビルからの警報でない場合、
        if (autoBo1.getKensakukeka().equals(ZERO)) {
            flg = false;
        }
        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, "自動配信抑止判定処理");
        return flg;
    }

}

/*
 * $Log: SupportAlarmAnalyzeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
