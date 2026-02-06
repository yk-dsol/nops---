package jp.co.ntt_f.ops.publishing.bizcomponent.support.alarm.alarmpublish;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0049SI4 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
//CWK2-0049SI4 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//CWK2-0093FC2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
//CWK2-0149FC 追加
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TermSbtConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmnotice.AlarmNoticePublishBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム配信機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 配信する対象端末の情報を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2006/02/16 CWK2-0089SI3 リソース改善対応。<br>
 *            2006/04/21 CWK2-0049SI4, CWK2-0126SI4 対応。<br>
 *            2006/05/17 CWK2-0261SI4 対応。<br>
 *            2006/07/04 CWK2-0255PT2 対応。<br>
 *            2006/07/13 CWK2-0041PT3 対応。<br>
 *            2006/07/18 CWK2-0149FC 対応。<br>
 *            2006/08/25 CWK2-0093FC2 対応<br>
 *            2006/09/20 CWK2-0142FC2 対応<br>
 *            2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 武正 貴嗣 初版
 * @author 2006/02/16 内海 淳 CWK2-0089SI3 リソース改善対応
 * @author 2006/04/21 内海 淳 CWK2-0049SI4, CWK2-0126SI4 対応
 * @author 2006/05/17 内海 淳 CWK2-0261SI4 対応
 * @author 2006/07/04 内海 淳 CWK2-0255PT2 対応
 * @author 2006/07/13 内海 淳 CWK2-0041PT3 対応
 * @author 2006/07/18 内海 淳 CWK2-0149FC 対応
 * @author 2006/08/25 藤本 勇人 CWK2-0093FC2 対応
 * @author 2006/09/20 藤本 勇人 CWK2-0142FC2 対応
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 */
public final class PublishTerminalCheckBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishTerminalCheckBC.java,v 1.2 2017/06/01 01:43:26 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム配信機能";

    /**
     * 電文ID（システムアラーム配信機能）です。
     */
    private static final String DENBUN_ID = "AF4106";

    // CWK2-0093FC2 追加開始
    /**
     * メッセージＩＤ（LF46001）です。
     */
    private static final String NO_ALARM_PUBLISHING_TERM = "LF46001";
    // CWK2-0093FC2 追加終了
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PublishTerminalCheckBC.class);

    /**
     * 配信済みの端末を保持します。
     */
    //CWK2-0049SI4 修正
    //Map deliveredTerminal = new HashMap();
    private Map deliveredTerminal = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public PublishTerminalCheckBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("●●●　端末チェックの開始" + this.getClass().getName());
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // リクエスト電文情報を取得
        AlarmDataGetBO reqBO = (AlarmDataGetBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // DAOに渡すBOを編集
        PublishTerminalCheckBO pubTermChk = new PublishTerminalCheckBO();

        int[] userkbnCd;                        // ユーザ区分CD
        int[] termPosCd;

        List resultAl = new ArrayList();        // 統制措置端末
        List resultTougou = new ArrayList();    // 監視端末（統合）
        List resultPinpoint = new ArrayList();  // 対象端末（ピンポイント）
        List resultTeiden = new ArrayList();    // 対象端末（停電）
        List resultYobi = new ArrayList();      // 対象端末（予備）

        // 配信端末情報を検索
        TerminalManageDAO termManage = new TerminalManageDAO();

        //CWK2-0255PT2 追加
        String strHostIpAddress = getHostIpAddress();

        if (MHH.isDebug()) {
            MHH.debug("▲▲▲通知端末種別コード" + reqBO.getTermTuchi());
        }

        try {
            //CWK2-0255PT2 削除開始
            ////CWK2-0049SI4 追加
            //String strHostIpAddress = getHostIpAddress();
            //CWK2-0255PT2 削除終了

            /*
             * Ａ．アラームの通知端末種別コードが'1'または'3'の場合は、統制措置端末を取得する。
             */
            if (TermSbtConstants.MONITORING == Integer.parseInt(reqBO.getTermTuchi())
                || TermSbtConstants.COUNTER_MEASURE == Integer.parseInt(reqBO.getTermTuchi())) {

                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲Ａ．統制措置端末を取得する");
                }

                // DAOの条件を設定(統制)
                pubTermChk.setKeihouKbn(null);      // 警報区分CD(なし)
                pubTermChk.setKtermSbt(null);       // 監視端末種別CD(なし)
                pubTermChk.setBillId(null);    // ビルID

                userkbnCd = new int[1];
                userkbnCd[0] = UserDivCdConstants.REGULATION_TERMINAL_USER; // 統制措置端末ユーザ(12)
                pubTermChk.setUserkbnCd(userkbnCd); // ユーザ区分CD

                termPosCd = new int[2];
                termPosCd[0] = 1;
                termPosCd[1] = 2;
                pubTermChk.setTermPosCd(termPosCd);

                pubTermChk.setSelectPattern(1);

                //CWK2-0049SI4 追加
                pubTermChk.setHostIpAddress(strHostIpAddress);  // 自ホストIPアドレス

                // 検索
                resultAl = (ArrayList)termManage.select(conn, pubTermChk);
            }

            /*
             * Ｂ．アラームの通知端末種別コードが'2'または'3'の場合は、監視端末を取得する。
             * 対象端末(統合)
             * 対象端末(ピンポイント)
             * 対象端末(停電)
             * 対象端末(予備)を取得する。
             */
            if (TermSbtConstants.CONTROL == Integer.parseInt(reqBO.getTermTuchi())
                    || TermSbtConstants.COUNTER_MEASURE == Integer.parseInt(reqBO.getTermTuchi())) {
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲Ｂ．監視端末を取得する");
                }

                /*
                 * 対象端末(統合)を取得する。
                 */
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲Ｂ１．対象端末(統合)を取得する");
                }
                // DAOの条件を設定
                pubTermChk.setKeihouKbn(null);  // 警報区分CD(業務統合)
                //CWK2-0089 SI3 リソース改善
                //pubTermChk.setKtermSbt(new Integer(KTermSbtConstants.MONITORING).toString());   // 監視端末種別CD(監視)
                pubTermChk.setKtermSbt(Integer.toString(KTermSbtConstants.MONITORING));   // 監視端末種別CD(監視)

                //CWK2-0261SI4 修正開始
                //userkbnCd = new int[1];
                //userkbnCd[0] = UserDivCdConstants.MONITORING_TERMINAL_USER; // 監視端末ユーザ(11)
                userkbnCd = new int[2];
                userkbnCd[0] = UserDivCdConstants.MONITORING_TERMINAL_USER; // 監視端末ユーザ(11)
                userkbnCd[1] = UserDivCdConstants.REGULATION_TERMINAL_USER; // 統制措置端末ユーザ(12)
                //CWK2-0261SI4 修正終了
                pubTermChk.setUserkbnCd(userkbnCd); // ユーザ区分CD

                pubTermChk.setBillId(reqBO.getBillId());    // ビルID

                termPosCd = new int[1];
                termPosCd[0] = 1;
                pubTermChk.setTermPosCd(termPosCd);

                pubTermChk.setSelectPattern(2);

                //CWK2-0255PT2 削除開始
                ////CWK2-0049SI4 追加
                //pubTermChk.setHostIpAddress(strHostIpAddress);  // 自ホストIPアドレス
                //CWK2-0255PT2 削除終了

                // 検索
                resultTougou = (ArrayList)termManage.select(conn, pubTermChk);

                /*
                 * 対象端末(ピンポイント)を取得する。
                 */
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲Ｂ２．対象端末(ピンポイント)を取得する");
                }
                // DAOの条件を設定
                pubTermChk.setKeihouKbn(null);  // 警報区分CD(なし))
                //CWK2-0089 SI3 リソース改善
                //pubTermChk.setKtermSbt(new Integer(KTermSbtConstants.PINPOINT).toString()); // 監視端末種別CD(監視)
                pubTermChk.setKtermSbt(Integer.toString(KTermSbtConstants.PINPOINT)); // 監視端末種別CD(監視)

                //CWK2-0262SI4 修正開始
                //userkbnCd = new int[1];
                userkbnCd = new int[2];
                //CWK2-0262SI4 修正終了
                userkbnCd[0] = UserDivCdConstants.MONITORING_TERMINAL_USER; // 監視端末ユーザ(11)
                //CWK2-0261SI4 追加
                userkbnCd[1] = UserDivCdConstants.REGULATION_TERMINAL_USER; // 統制措置端末ユーザ(12)
                pubTermChk.setUserkbnCd(userkbnCd); // ユーザ区分CD

                pubTermChk.setBillId(reqBO.getBillId());    // ビルID

                termPosCd = new int[1];
                termPosCd[0] = 1;
                pubTermChk.setTermPosCd(termPosCd);

                pubTermChk.setSelectPattern(3);

                //CWK2-0255PT2 削除開始
                ////CWK2-0049SI4 追加
                //pubTermChk.setHostIpAddress(strHostIpAddress);  // 自ホストIPアドレス
                //CWK2-0255PT2 削除終了

                // 検索
                resultPinpoint = (ArrayList)termManage.select(conn, pubTermChk);

                /*
                 * 対象端末(停電)を取得する。
                 */
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲Ｂ３．対象端末(停電)を取得する");
                }
                // DAOの条件を設定
                //CWK2-0089 SI3 リソース改善 修正開始
                //pubTermChk.setKeihouKbn((new Integer(KeihouKbnConstants.POWER_FAILURE)).toString()); // 警報区分CD(停電)
                //pubTermChk.setKtermSbt(new Integer(KTermSbtConstants.MONITORING).toString());        // 監視端末種別CD(監視)
                pubTermChk.setKeihouKbn(Integer.toString(KeihouKbnConstants.POWER_FAILURE)); // 警報区分CD(停電)
                pubTermChk.setKtermSbt(Integer.toString(KTermSbtConstants.MONITORING));        // 監視端末種別CD(監視)
                //CWK2-0089 SI3 リソース改善 修正終了

                //CWK2-0261SI4 修正開始
                //userkbnCd = new int[1];
                //userkbnCd[0] = UserDivCdConstants.MONITORING_TERMINAL_USER;          // 監視端末ユーザ(11)
                userkbnCd = new int[2];
                userkbnCd[0] = UserDivCdConstants.MONITORING_TERMINAL_USER;          // 監視端末ユーザ(11)
                userkbnCd[1] = UserDivCdConstants.REGULATION_TERMINAL_USER;          // 統制措置端末ユーザ(12)
                //CWK2-0261SI4 修正終了
                pubTermChk.setUserkbnCd(userkbnCd); // ユーザ区分CD

                pubTermChk.setBillId(reqBO.getBillId());    // ビルID

                termPosCd = new int[1];
                termPosCd[0] = 1;
                pubTermChk.setTermPosCd(termPosCd);

                pubTermChk.setSelectPattern(4);

                //CWK2-0255PT2 削除開始
                ////CWK2-0049SI4 追加
                //pubTermChk.setHostIpAddress(strHostIpAddress);  // 自ホストIPアドレス
                //CWK2-0255PT2 削除終了

                // 検索
                resultTeiden = (ArrayList)termManage.select(conn, pubTermChk);

                /*
                 * 対象端末(予備)を取得する。
                 */
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲Ｂ４．対象端末(予備)を取得する");
                }
                // DAOの条件を設定
                pubTermChk.setKeihouKbn(null);                                           // 警報区分CD(なし)
                //CWK2-0126SI4 修正開始
                ////CWK2-0089 SI3 リソース改善
                ////pubTermChk.setKtermSbt(new Integer(KTermSbtConstants.SPARE).toString()); // 監視端末種別CD(予備)
                //pubTermChk.setKtermSbt(Integer.toBinaryString(KTermSbtConstants.SPARE)); // 監視端末種別CD(予備)
                pubTermChk.setKtermSbt(Integer.toString(KTermSbtConstants.SPARE)); // 監視端末種別CD(予備)
                //CWK2-0126SI4 修正終了

                userkbnCd = new int[0];
                pubTermChk.setUserkbnCd(userkbnCd); // ユーザ区分CD

                pubTermChk.setBillId(null);    // ビルID

                termPosCd = new int[1];
                termPosCd[0] = 1;
                pubTermChk.setTermPosCd(termPosCd);

                pubTermChk.setSelectPattern(5);

                //CWK2-0255PT2 削除開始
                ////CWK2-0049SI4 追加
                //pubTermChk.setHostIpAddress(strHostIpAddress);  // 自ホストIPアドレス
                //CWK2-0255PT2 削除終了

                // 検索
                resultYobi = (ArrayList)termManage.select(conn, pubTermChk);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 通知端末種別コードが存在しない場合
        if (TermSbtConstants.MONITORING != Integer.parseInt(reqBO.getTermTuchi())
                && TermSbtConstants.CONTROL != Integer.parseInt(reqBO.getTermTuchi())
                && TermSbtConstants.COUNTER_MEASURE != Integer.parseInt(reqBO.getTermTuchi())) {
            if (MHH.isDebug()) {
                MHH.debug("通知端末種別CDが不正です。：通知端末種別CD=" + reqBO.getTermTuchi());
            }
            // CWK2-0142FC2 修正開始
            //writeFatalErrorLog("LZ00108", new String[] {"E_TERM", reqBO.getTermTuchi()}, null);
            writeErrorLog("LZ00108", new String[] {"E_TERM", reqBO.getTermTuchi()}, null);
            // CWK2-0142FC2 修正終了
            throw new EscapeBusinessComponentException();
        }

        // 配信対象（統制）の端末が無い場合
        if (TermSbtConstants.MONITORING == Integer.parseInt(reqBO.getTermTuchi())
                && resultAl.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("配信対象（統制）の端末がありません");
            }
            // CWK2-0093FC2 修正開始
            //writeFatalErrorLog("LZ00104", new String[] {termManage.createSql(pubTermChk)}, null);
            writeErrorLog(NO_ALARM_PUBLISHING_TERM, new String[] {reqBO.getAlmNm()}, null);
            throw new EscapeBusinessComponentException();
        }

        // 配信対象（監視）の端末が無い場合
        if (TermSbtConstants.CONTROL == Integer.parseInt(reqBO.getTermTuchi())
                && resultTougou.size() == 0
                && resultPinpoint.size() == 0
                && resultTeiden.size() == 0
                && resultYobi.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("配信対象（監視）の端末がありません");
            }
            // CWK2-0093FC2 修正開始
            //writeFatalErrorLog("LZ00104", new String[] {termManage.createSql(pubTermChk)}, null);
            writeErrorLog(NO_ALARM_PUBLISHING_TERM, new String[] {reqBO.getAlmNm()}, null);
            throw new EscapeBusinessComponentException();
        }

        // 配信対象（統制・監視）の端末が無い場合
        if (TermSbtConstants.COUNTER_MEASURE == Integer.parseInt(reqBO.getTermTuchi())
                && resultAl.size() == 0
                && resultTougou.size() == 0
                && resultPinpoint.size() == 0
                && resultTeiden.size() == 0
                && resultYobi.size() == 0) {

            if (MHH.isDebug()) {
                MHH.debug("配信対象（統制・監視）の端末がありません");
            }
            // CWK2-0093FC2 修正開始
            //writeFatalErrorLog("LZ00104", new String[] {termManage.createSql(pubTermChk)}, null);
            writeErrorLog(NO_ALARM_PUBLISHING_TERM, new String[] {reqBO.getAlmNm()}, null);
            throw new EscapeBusinessComponentException();
        }

        // 結果電文に情報を設定
        AlarmNoticePublishBO resBO = editAlmNtcPubBO(reqBO);

        if (MHH.isDebug()) {
            MHH.debug("▲▲▲Ｃ．見つかった(統制)の数:" + resultAl.size());
            MHH.debug("▲▲▲Ｃ．見つかった対象端末(統合)の数:" + resultTougou.size());
            MHH.debug("▲▲▲Ｃ．見つかった対象端末(ピンポイント)の数:" + resultPinpoint.size());
            MHH.debug("▲▲▲Ｃ．見つかった対象端末(停電)の数:" + resultTeiden.size());
            MHH.debug("▲▲▲Ｃ．見つかった対象端末(予備)の数:" + resultYobi.size());
        }

        /*
         * 統制措置端末へ配信
         */
        // 統制端末への配信
        if (MHH.isDebug()) {
            MHH.debug("▲▲▲Ｃ．(統制)に電文を送信する");
        }
        //CWK2-0255PT2 修正開始
        //sendMessage(resultAl, resBO);
        sendMessage(resultAl, resBO, strHostIpAddress);
        //CWK2-0255PT2 修正終了

        /*
         * 監視端末へ配信
         */
        int deliveredCount = 0;
        // 対象端末(統合)への配信
        if (MHH.isDebug()) {
            MHH.debug("▲▲▲Ｃ．対象端末(統合)に電文を送信する");
        }
        //CWK2-0255PT2 修正開始
        //deliveredCount = sendMessage(resultTougou, resBO);
        deliveredCount = sendMessage(resultTougou, resBO, strHostIpAddress);
        //CWK2-0255PT2 修正終了

        if (deliveredCount == 0) {
            // 対象端末(ピンポイント)への配信
            if (MHH.isDebug()) {
                MHH.debug("▲▲▲Ｃ．対象端末(ピンポイント)に電文を送信する");
            }
            //CWK2-0255PT2 修正開始
            //deliveredCount = sendMessage(resultPinpoint, resBO);
            deliveredCount = sendMessage(resultPinpoint, resBO, strHostIpAddress);
            //CWK2-0255PT2 修正終了

            if (deliveredCount == 0) {
                // 対象端末(停電)への配信
                if (MHH.isDebug()) {
                    MHH.debug("▲▲▲Ｃ．対象端末(停電)に電文を送信する");
                }
                //CWK2-0255PT2 修正開始
                //deliveredCount = sendMessage(resultTeiden, resBO);
                deliveredCount = sendMessage(resultTeiden, resBO, strHostIpAddress);
                //CWK2-0255PT2 修正終了

                if (deliveredCount == 0) {
                    // 対象端末(予備)への配信
                    if (MHH.isDebug()) {
                        MHH.debug("▲▲▲Ｃ．見つかった対象端末(予備)に電文を送信する");
                    }
                    //CWK2-0255PT2 修正開始
                    //deliveredCount = sendMessage(resultYobi, resBO);
                    deliveredCount = sendMessage(resultYobi, resBO, strHostIpAddress);
                    //CWK2-0255PT2 修正終了
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("●●●端末チェック終了。" + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 指定された端末にアラームを配信成功件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param targetTerminal 配信対象端末
     * @param message 配信メッセージ
     * @param hostIpAddress 自ホストIPアドレス
     * @return 配信成功数
     */
    //CWK2-0255PT2 修正開始
    //private int sendMessage(List targetTerminal, AlarmNoticePublishBO message) {
    private int sendMessage(List targetTerminal, AlarmNoticePublishBO message, String hostIpAddress) {
    //CWK2-0255PT2 修正終了
        int deliverdCount = 0;
        // (配信対象監視)端末管理IDが存在する間、電文を送信する。
        for (int i = 0; i < targetTerminal.size(); i++) {
            // 端末管理IDを取得
            PublishTerminalCheckBO bo = (PublishTerminalCheckBO)targetTerminal.get(i);
            //CWK2-0255PT2 追加開始
            if (hostIpAddress != null && hostIpAddress.equals(bo.getServerIpAddress())) {
                if (MHH.isDebug()) {
                    MHH.debug("管理サーバが一致する為、配信処理を行います。");
                }
            //CWK2-0255PT2 追加終了
                if ((String)deliveredTerminal.get(bo.getTermId()) == null) {
                    //未送信の端末の場合
                    message = editAlmNtcPubBOHeader(message, bo);
                    try {
                        // 配信実行
                        sendSpecificTerminal(bo.getTermId(), message);
                        // 配信成功フラグを立てる
                        deliveredTerminal.put(bo.getTermId(), "1");
                        // 配信成功数更新
                        deliverdCount++;

                        if (MHH.isDebug()) {
                            MHH.debug("端末管理ID[" + bo.getTermId() + "] への配信に成功しました。");
                        }
                    } catch (EscapeBusinessComponentException e) {
                        // 通知に失敗しても次の端末の通知を行う
                        if (MHH.isDebug()) {
                            MHH.debug("端末管理ID[" + bo.getTermId() + "] への配信に失敗しました。");
                        }
                    }
                }
            //CWK2-0255PT2 追加開始
            } else {
                // 配信サーバが一致しない端末が合った場合は配信成功数をカウントアップ返却する。
                if (MHH.isDebug()) {
                    MHH.debug("管理サーバが一致しない為、配信処理を行いません。");
                }
                deliverdCount++;
            }
            //CWK2-0255PT2 追加終了
        }
        return deliverdCount;
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     * @param e 出力する例外
     */
    //CWK2-0049SI4 修正
    //public void writeFatalErrorLog(String messageId, String[] messageValues, Throwable e) {
    private void writeFatalErrorLog(String messageId, String[] messageValues, Throwable e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }

// CWK2-0093FC2追加開始
    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     * @param e 出力する例外
     */
    private void writeErrorLog(String messageId, String[] messageValues, Throwable e) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }
//  CWK2-0093FC2追加終了

    /**
     * <p>[概 要] 送信電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 配信端末情報取得クラス
     * @return アラーム通知画面起動要求
     */
    private AlarmNoticePublishBO editAlmNtcPubBO(AlarmDataGetBO bo) {

        AlarmNoticePublishBO retBO = new AlarmNoticePublishBO();

        retBO.setMessageId(DENBUN_ID);              // 電文ID
        retBO.setAlmsId(bo.getAlmsId());            // アラーム設定ID
        retBO.setAlmSbt(bo.getAlmSbt());            // アラーム種別
        retBO.setSitenNm(bo.getSitenNm());          // エリア
        retBO.setEigyoNm(bo.getEigyoNm());          // 県域
        retBO.setScNm(bo.getScNm());                // サービスセンタ
        retBO.setBillNm(bo.getBillTaNm());          // ビル
        retBO.setTaiouSotNm(bo.getTaiouSotNm());    // 設備情報（共有）
        retBO.setSotNm2(bo.getSotNm2());            // 設備情報（個別）
        //CWK2-0149FC 修正開始
        //retBO.setGoki(bo.getGoki());                // 号機
        if (bo.getGoki() == null) {                 // 号器
            retBO.setGoki(Integer.toString(NullValueConstants.INT_NULL));
        } else {
            retBO.setGoki(bo.getGoki());
        }
        //CWK2-0149FC 修正終了
        retBO.setAlmNm(bo.getAlmNm());              // アラーム名称
        retBO.setTuchiNm(bo.getTuchiNm());          // 通知内容
        retBO.setTaiouId(bo.getTaiouId());          // 対応ID
        retBO.setScCd(bo.getScCd());                // サービスセンタCD
        retBO.setBillId(bo.getBillId());            // ビルID
        retBO.setBilRank(bo.getBilRank());          // ビルランク
        retBO.setFloorCd(bo.getFloorCd());          // 設置フロアCD
        retBO.setFloorNm(bo.getFloorTaNm());        // 設置フロア名称
        retBO.setSotiId(bo.getSotiId());            // 監視装置ID
        //CWK2-0149FC 修正開始
        ////CWK2-0041PT3 修正開始
        //////CWK2-0255PT2 修正開始
        //////retBO.setSotiNm(bo.getTaiouSotNm());        // 監視装置名称
        ////retBO.setSotiNm(bo.getTaiouSotNm()
        ////        + " " + bo.getSotNm2());        // 監視装置名称
        //////CWK2-0255PT2 修正終了
        //if (bo.getSotNm2() != null
        //        && bo.getSotNm2().length() > 0) {
        //    retBO.setSotiNm(bo.getTaiouSotNm()
        //            + " " + bo.getSotNm2());        // 監視装置名称
        //} else {
        //    retBO.setSotiNm(bo.getTaiouSotNm());    // 監視装置名称
        //}
        ////CWK2-0041PT3 修正終了
        String strSotNm = null;
        if (bo.getSotNm2() != null
                && bo.getSotNm2().length() > 0) {
            strSotNm = bo.getTaiouSotNm()
                    + " " + bo.getSotNm2();         // 監視装置名称
        } else {
            strSotNm = bo.getTaiouSotNm();          // 監視装置名称
        }
        if (strSotNm == null || strSotNm.length() <= 0) {
            strSotNm = "－";
        }
        retBO.setSotiNm(strSotNm);
        //CWK2-0149FC 修正終了
        retBO.setSisnkaiCd(bo.getSisnkaiSotaCd());  // 資産管理会社CD
        retBO.setSisnkaiNm(bo.getSisnkaiTaNm());    // 資産管理会社名称
        retBO.setTaiouNo(bo.getTaiouNo());          // 対応番号
        retBO.setAlmKidoFlg(bo.getAlmKidoFlg());    // アラーム起動設定フラグ
        retBO.setKnniKidoMdt(bo.getKanniKidoMdt()); // 簡易起動時間
        retBO.setTuchiIntval(bo.getTuchiIntval());  // 通知時隔
        retBO.setTuchiMtm(bo.getTuchiMtm());        // 通知時間
        retBO.setOrikaeFlg(bo.getOrikaeFlg());      // 繰り返し有効フラグ
        retBO.setSitenCd(bo.getSitenCd());          // ブロック支店CD
        retBO.setWeOpcFlg(bo.getWeOpcFlg());        // 東西OPC判別フラグ
        retBO.setEigyoCd(bo.getEigyoCd());          // 県域支店CD

        //CWK2-0149FC 追加開始
        if (MHH.isDebug()) {
            MHH.debug("retBO:" + retBO.toString());
        }
        //CWK2-0149FC 追加終了

        return retBO;
    }

    /**
     * <p>[概 要] 送信電文ヘッダを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
     * @param anpbo アラーム通知配信端末情報取得クラス
     * @param ptcbo アラーム端末チェック情報取得クラス
     * @return アラーム通知配信端末情報取得クラス
     */
    private AlarmNoticePublishBO editAlmNtcPubBOHeader(AlarmNoticePublishBO anpbo,
            PublishTerminalCheckBO ptcbo)  {

        // III-V1-5-1 削除開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //anpbo.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
        // III-V1-5-1 削除終了
        anpbo.setSenderFunctionId(PublishingFunctionIdConstants.ALARM_PUBLISHER);
        anpbo.setSenderFunctionName(PublishingFunctionNameConstants.ALARM_PUBLISHER);
        InetAddress localhostname = null;
        String sendFromAddress = "";
        try {
            localhostname = InetAddress.getLocalHost();
            sendFromAddress = localhostname.getAddress().toString();
        } catch (Exception e) {
            //CWK2-0049SI4 修正終了
            //MHH.debug("送信元IPアドレスの取得に失敗しました");
            if (MHH.isDebug()) {
                MHH.debug("送信元IPアドレスの取得に失敗しました");
            }
            //CWK2-0049SI4 修正終了
        }
        anpbo.setSenderIpAddress(sendFromAddress);
        anpbo.setClientId(ptcbo.getTermId());

        if (MHH.isDebug()) {
            InetAddress host = null;
            try {
                host = InetAddress.getByName(ptcbo.getTermId());
            } catch (UnknownHostException e1) {
                MHH.debug("送信先IPアドレスの取得に失敗しました");
            }
            MHH.debug("端末管理ID：" + ptcbo.getTermId());
            MHH.debug("送信先IPアドレス：" + host.getHostAddress());
        }

        return anpbo;
    }

    //CWK2-0049SI4 追加開始
    /**
     * <p>[概 要] 自ホストのIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0049SI4対応により追加。</p>
     * @return 自ホストIPアドレス
     */
    private String getHostIpAddress() {
        String returnIpAddress = null;
        String ipAddress1 = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String ipAddress2 = getMyIpAddress();

        if (MHH.isDebug()) {
            MHH.debug("■ipAddress1:" + ipAddress1);
            MHH.debug("■ipAddress2:" + ipAddress2);
        }

        if (ipAddress1 != null) {
            returnIpAddress = ipAddress1;
        } else if (ipAddress2 != null) {
            returnIpAddress = ipAddress2;
        } else {
            // 取得できなかった場合。
            if (MHH.isDebug()) {
                MHH.debug("□IPアドレスの取得が出来ませんでした。");
            }
        }

        return returnIpAddress;
    }
    //CWK2-0049SI4 追加終了

    //CWK2-0049SI4 追加開始
    /**
     * <p>[概 要] 自端末のIPAddressの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0049SI4対応により追加。</p>
     * @return 自端末のIPAddress
     */
    private static String getMyIpAddress() {

        String strIpAddress = null;
        try {
            strIpAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("□自端末のIPアドレスの取得に失敗しました。");
            }
            strIpAddress = null;
        }
        return strIpAddress;
    }
    //CWK2-0049SI4 追加終了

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
 * $Log: PublishTerminalCheckBC.java,v $
 * Revision 1.2  2017/06/01 01:43:26  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
