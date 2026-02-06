package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.AutoRekkaHanteiCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 劣化判定運転状態取得処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/12 v2_2-51 変更</p>
 * <p>[履 歴] 2007/02/26 CW22-0043 SI 修正</p>
 * <p>[履 歴] 2013/08/13 故障管理ID:0001668 変更</p>
 * <p>Copyright(c) 2005,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2007/01/12 野崎 啓史 v2_2-51 変更
 * @author 2007/02/26 野崎 啓史 CW22-0043 SI 修正
 * @author 2013/08/13 水野 陽一 故障管理ID:0001668 変更
 */
public final class LostJudgeOpeStatGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostJudgeOpeStatGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "劣化判定運転状態取得処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0501";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(LostJudgeOpeStatGetBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 前レコードの監視装置IDです。
     */
    private String zenSotiId = null;

    /**
     * 自動劣化判定運転状態登録情報です。
     */
    private AutoLostEntryInfoBO lostEntryBo = new AutoLostEntryInfoBO();

    /**
     * 前回試験実施日時です。
     */
    private Timestamp sikenLastMdt = null;

    /**
     * 前回試験結果です。
     */
    private int bsknSt = NullValueConstants.INT_NULL;

    // 故障管理ID:0001668 追加開始
    /**
     * 開始終了ワード待ちステータスの「初期状態」のステータスです。
     */
    private static final int INIT = 0;

    /**
     * 開始終了ワード待ちステータスの「終了ワード待ち」のステータスです。
     */
    private static final int WAITING_END_WORD = 3;
    // 故障管理ID:0001668 追加終了

    /**
     * 次回劣化判定日時です。
     */
    private Timestamp sikenNextMdt = null;

    /**
     * 容量です。
     */
    private String yoryo = null;

    //v2_2-51 追加開始
    /**
     * 前回試験実施日時+容量の場合の容量です。
     */
    private String ldvYoryo = null;
    //v2_2-51 追加終了

    /**
     * 診断計測名称です。
     */
    private String sindanKeisokuNm = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LostJudgeOpeStatGetBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public LostJudgeOpeStatGetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 劣化判定運転状態取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測終了要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測終了要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // 劣化判定運転状態取得情報を受信します。
        LostJudgeOpeStatGetInfoBO recvBo = (LostJudgeOpeStatGetInfoBO) context
                        .get(LostJudgeOpeStatGetInfoBO.PARAM_KEY);
        MHH.debug("劣化判定運転状態取得情報：" + recvBo);
        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 前レコードの監視装置IDと現レコードの監視装置IDが異なる場合
            if (zenSotiId != null && !recvBo.getSotiId().equals(zenSotiId)) {
                // 自動劣化判定運転状態登録
                autoLostJudgeOpeStatEntry(conn, recvBo);

                //v2_2-51 追加開始
                lostEntryBo = new AutoLostEntryInfoBO();
                zenSotiId = null;
                sikenLastMdt = null;
                bsknSt = NullValueConstants.INT_NULL;
                sikenNextMdt = null;
                yoryo = null;
                ldvYoryo = null;
                sindanKeisokuNm = null;
                //v2_2-51 追加終了

                //CW22-0043SI 追加開始
                // contextの自動劣化登録情報をクリア
                context.put(AutoLostEntryInfoBO.PARAM_KEY, null);
                //CW22-0043SI 追加終了
            }

            // 故障管理ID:0001668追加行
            // 取得完了受付処理から渡された開始終了ワード待ちステータスを取得
            int rekkaStartEndWord = recvBo.getRekkaStartEndWordStat();

            // 運転状態情報が形式5の場合
            if (Integer.parseInt(recvBo.getOpe1().substring(0, 1)) == 5) {
                //v2_2-51 変更開始
                //// 自動劣化判定結果識別が"前回劣化判定日時"の場合
                //if (recvBo.getAutorekkahanteiCd() == AutoRekkaHanteiCdConstants.LAST_DATE) {
                //    // 診断計測名称を取得する
                //    sindanKeisokuNm = recvBo.getSindanKeisokuNm();
                //    // 前回試験実施日時を取得する。
                //    String lastMdt = "20" + recvBo.getOpe1().substring(10, 20);
                //    SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmm");
                //    sikenLastMdt = new Timestamp(format.parse(lastMdt).getTime());
                //    // 前回試験結果(診断計測CD)を取得する。
                //    bsknSt = Integer.parseInt(recvBo.getOpe1().substring(2, 4));
                //    if (MHH.isDebug()) {
                //        MHH.debug("前回試験実施日時：" + sikenLastMdt);
                //        MHH.debug("前回試験結果：" + bsknSt);
                //        MHH.debug("診断計測名称：" + sindanKeisokuNm);
                //    }
                //}
                // 自動劣化判定結果識別が"前回劣化判定日時"の場合
                // 自動劣化判定結果識別が"前回劣化判定日時、容量"の場合
                if (recvBo.getAutorekkahanteiCd() == AutoRekkaHanteiCdConstants.LAST_DATE
                        || recvBo.getAutorekkahanteiCd() == AutoRekkaHanteiCdConstants.LAST_DATE_VOLUME) {
                    // 故障管理ID:0001668 追加行
                    // 開始終了ワード待ちステータスが「初期状態」または「終了ワード待ち」の場合
                    if (rekkaStartEndWord == INIT || rekkaStartEndWord == WAITING_END_WORD) {
                        // 前回試験実施日時を取得する。
                        Timestamp tempSikenLastMdt = perseTimestamp(recvBo.getOpe1());
                         if ((sikenLastMdt == null && bsknSt ==  NullValueConstants.INT_NULL
                                         && sindanKeisokuNm == null && ldvYoryo == null)
                                 || (tempSikenLastMdt != null
                                         && (sikenLastMdt == null || tempSikenLastMdt.after(sikenLastMdt)))) {
                             // 設定済みの前回劣化判定日時より新しければ更新
                             // 診断計測名称
                             sindanKeisokuNm = recvBo.getSindanKeisokuNm();
                             // 前回試験実施日時
                             sikenLastMdt = tempSikenLastMdt;
                             // 前回試験結果(診断計測CD)
                             bsknSt = Integer.parseInt(recvBo.getOpe1().substring(2, 4));
                             ldvYoryo = null;
                             if (MHH.isDebug()) {
                                 MHH.debug("前回試験実施日時：" + sikenLastMdt);
                                 MHH.debug("前回試験結果：" + bsknSt);
                                 MHH.debug("診断計測名称：" + sindanKeisokuNm);
                             }

                             if (recvBo.getAutorekkahanteiCd() == AutoRekkaHanteiCdConstants.LAST_DATE_VOLUME) {
                                 // 故障管理ID:0001668 追加行
                                 // 開始終了ワード待ちステータスが「初期状態」の場合のみ、容量の設定を行う。
                                 if (rekkaStartEndWord == INIT) {
                                     // 蓄電池容量(計測値)
                                     ldvYoryo = recvBo.getOpe1().substring(4, 10);
                                     if (MHH.isDebug()) {
                                         MHH.debug("容量（前回設定日時+容量）：" + ldvYoryo);
                                     }
                                 // 故障管理ID:0001668 追加行
                                 }
                             }
                         }
                    // 故障管理ID:0001668 追加行
                    }
                    //v2_2-51 変更終了
                }

                // 自動劣化判定結果識別が"次回劣化判定日時"の場合
                if (recvBo.getAutorekkahanteiCd() == AutoRekkaHanteiCdConstants.NEXT_DATE) {
                    // 次回試験実施日時を取得する。
                    //v2_2-51 変更開始
                    //String nextMdt = "20" + recvBo.getOpe1().substring(10, 20);
                    //SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmm");
                    //sikenNextMdt = new Timestamp(format.parse(nextMdt).getTime());
                    //if (MHH.isDebug()) {
                    //    MHH.debug("次回劣化判定日時：" + sikenNextMdt);
                    //}
                    Timestamp tempSikenNextMdt = perseTimestamp(recvBo.getOpe1());
                    if (sikenNextMdt == null
                            || (tempSikenNextMdt != null && tempSikenNextMdt.after(sikenNextMdt))) {
                        sikenNextMdt = tempSikenNextMdt;
                        if (MHH.isDebug()) {
                            MHH.debug("次回劣化判定日時：" + sikenNextMdt);
                        }
                    }
                    //v2_2-51 変更終了
                }
            }
            // 運転状態情報が形式3又は形式5の場合
            if (Integer.parseInt(recvBo.getOpe1().substring(0, 1)) == 5
                            || Integer.parseInt(recvBo.getOpe1().substring(0, 1)) == 3) {

                // 故障管理ID:0001668 追加行
                // 開始終了ワード待ちステータスが「初期状態」の場合のみ、容量の設定を行う。
                if (rekkaStartEndWord == INIT) {
                    //v2_2-51 変更開始
                    // 自動劣化判定結果識別が"容量"の場合
                    //if (recvBo.getAutorekkahanteiCd() == AutoRekkaHanteiCdConstants.VOLUME) {
                    if (recvBo.getAutorekkahanteiCd() == AutoRekkaHanteiCdConstants.VOLUME && yoryo == null) {
                    //v2_2-51 変更終了
                        // 蓄電池容量(計測値)を取得
                        yoryo = recvBo.getOpe1().substring(4, 10);
                        if (MHH.isDebug()) {
                            MHH.debug("容量：" + yoryo);
                        }
                    }
                // 故障管理ID:0001668 追加行
                }
            } else {
                // 運転状態情報の形式が3でなく、且つ5でない場合は処理終了
                if (MHH.isDebug()) {
                    MHH.debug("処理を終了します。");
                }
                return;
            }
            // 自動劣化判定運転状態登録情報を編集
            lostEntryBo.setSikenLastMdt(sikenLastMdt);
            lostEntryBo.setBsknSt(bsknSt);
            lostEntryBo.setSindanKeisokuNm(sindanKeisokuNm);

            // 故障管理ID:0001668 追加行
            // 開始終了ワード待ちステータスが「初期状態」の場合
            if (rekkaStartEndWord == INIT) {
                //v2_2-51 変更開始
                //lostEntryBo.setYoryo(yoryo);
                if (ldvYoryo != null) {
                    lostEntryBo.setYoryo(ldvYoryo);
                } else {
                    lostEntryBo.setYoryo(yoryo);
                }
                //v2_2-51 変更終了
            // 故障管理ID:0001668 追加行
            }

            lostEntryBo.setSikenNextMdt(sikenNextMdt);
            //CW22-0043SI 追加行
            lostEntryBo.setSotiId(recvBo.getSotiId());

            // 自動劣化登録情報をcontextにセット
            context.put(AutoLostEntryInfoBO.PARAM_KEY, lostEntryBo);
            // 前レコードの監視装置IDに今回の監視装置IDを入れる
            zenSotiId = recvBo.getSotiId();
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        //v2_2-51 削除開始
        //} catch (ParseException e) {
        //    // 起こり得ない
        //    return;
        //v2_2-51 削除終了
        }
    }

    /**
     * <p>[概 要] 自動劣化判定運転状態登録処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @throws SQLException DBエラー
     */
    private void autoLostJudgeOpeStatEntry(DBConnection conn,
                    LostJudgeOpeStatGetInfoBO recvBo) throws SQLException {
        // 自動劣化判定運転状態登録
        AutoLostJudgeOpeStatEntryBO paramBo = new AutoLostJudgeOpeStatEntryBO();
        // 登録条件
        paramBo.setSotiId(zenSotiId);

        //v2_2-51 追加開始
        AutoLostJudgeOpeStatNewstGetBO newstBo = new AutoLostJudgeOpeStatNewstGetBO();
        newstBo.setSotiId(zenSotiId);

        // 自動劣化判定運転状態最新取得
        AutoLostJudgeOpeStatNewstGetDAO newstDao = new AutoLostJudgeOpeStatNewstGetDAO(null);
        Iterator newstIt = newstDao.select(conn, newstBo).iterator();

        // 自動劣化判定運転状態登録項目取得
        AutoLostJudgeOpeStatGetDAO getDao = new AutoLostJudgeOpeStatGetDAO(null);
        Iterator getIt = getDao.select(conn, paramBo).iterator();
        if (getIt.hasNext()) {
            paramBo = (AutoLostJudgeOpeStatEntryBO)getIt.next();
        } else {
            if (MHH.isDebug()) {
                MHH.debug("登録項目が取得できない為、自動劣化判定運転状態の登録を行いません。");
            }
            return;
        }

        if (newstIt.hasNext()) {
            newstBo = (AutoLostJudgeOpeStatNewstGetBO)newstIt.next();
            if (newstBo.getFloorCd() == paramBo.getFloorCd()
                    && isStringEquals(newstBo.getFloorNm(), paramBo.getFloorNm())
                    && newstBo.getKsouchiRid() == paramBo.getKsouchiRid()
                    && isTimestampEquals(newstBo.getSikenLastMdt(), lostEntryBo.getSikenLastMdt())
                    && newstBo.getBsknSt() == lostEntryBo.getBsknSt()
                    && isStringEquals(newstBo.getSindanKeisokuNm(), lostEntryBo.getSindanKeisokuNm())
                    && isStringEquals(newstBo.getYoryo(), lostEntryBo.getYoryo())
                    && isTimestampEquals(newstBo.getSikenNextMdt(), lostEntryBo.getSikenNextMdt())) {
                if (MHH.isDebug()) {
                    MHH.debug("最新情報と今回抽出した項目が同じ為、自動劣化判定運転状態の登録を行いません。");
                }
                return;
            }
        }
        //v2_2-51 追加終了

        // 登録内容
        paramBo.setSikenLastMdt(lostEntryBo.getSikenLastMdt());
        paramBo.setBsknSt(lostEntryBo.getBsknSt());
        paramBo.setSindanKeisokuNm(lostEntryBo.getSindanKeisokuNm());
        paramBo.setYoryo(lostEntryBo.getYoryo());
        paramBo.setSikenNextMdt(lostEntryBo.getSikenNextMdt());
        paramBo.setRecUpdateId(FUNCTION_ID);
        AutoLostJudgeOpeStatEntryDAO dao = new AutoLostJudgeOpeStatEntryDAO(null);
        dao.insert(conn, paramBo);
    }

    /**
     * <p>[概 要] 診断計測日時をTimestamp型に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/15 v2_2-51 追加</p>
     * @param ope1 運転状態情報１
     * @return 診断計測日時
     */
    private Timestamp perseTimestamp(String ope1) {
        try {
            String parseTime = "20" + ope1.substring(10, 20);
            SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmm");
            return new Timestamp(format.parse(parseTime).getTime());
        } catch (ParseException e) {
            if (MHH.isDebug()) {
                MHH.debug("日付書式が無効です。");
            }
            return null;
        }
    }

    /**
     * <p>[概 要] Stringをトリミングし、比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-51 追加</p>
     * @param str1 比較対象文字列１
     * @param str2 比較対象文字列２
     * @return 同一であればtrue
     */
    private boolean isStringEquals(String str1, String str2) {
        if ((str1 == null && str2 == null)
                || (str1 != null && str2 != null && str1.trim().equals(str2.trim()))) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] Timestampを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-51 追加</p>
     * @param time1 比較対象時間１
     * @param time2 比較対象時間２
     * @return 同一であればtrue
     */
    private boolean isTimestampEquals(Timestamp time1, Timestamp time2) {
        if ((time1 == null && time2 == null)
                || (time1 != null && time2 != null && time1.equals(time2))) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: LostJudgeOpeStatGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */