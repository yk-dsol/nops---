package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage.SelectNoticeInfoSotiInfoDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム管理機能、アラームタイマ管理機能の共通処理です。</p>
 * <p>[詳 細] アラーム管理機能とアラームタイマ管理機能にて
 *            共通で行われている処理です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/18 v3_2-35 新規
 *            2008/04/08 CW32-0438SI バグ改修</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/18 井堀 亮佑 初版
 * @author 2008/04/08 井堀 亮佑 CW32-0438SI バグ改修
 */
public abstract class NoticeInfoCommonBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoCommonBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置を表す定数です。
     */
    protected static int E_SOTI = 1;

    /**
     * 情報転送装置を表す定数です。
     */
    protected static final int E_XFER = 2;

    /**
     * 情報転送装置ユニットを表す定数です。
     */
    protected static final int E_XFERUNIT = 3;

    /**
     * センタ接続装置を表す定数です。
     */
    protected static final int E_CENTER_DIV = 4;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoCommonBC.class);
    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム管理機能、アラームタイマ管理機能の共通処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected NoticeInfoCommonBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected NoticeInfoCommonBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 装置に関係する警報情報であるかどうかを返します。</p>
     * <p>[詳 細] 警報識別ＣＤが「１：地気変化通知、２：計測しきい値警報、
     *            ３：時間しきい値警報、４：マクロ警報」、又は
     *            警報識別ＣＤが「５：通信異常警報」且つ、
     *            警報識別詳細ＣＤが「１３：装置通信異常」又は
     *            １４：ＳＮＭＰ装置通信異常」の場合trueを返却する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別ＣＤ
     * @param keihoSistCd 警報識別詳細ＣＤ
     * @return 装置に関係する警報情報なら true、そうでなければ false
     */
    protected boolean isSotiAlarmInfo(int keihoSibtCd, int keihoSistCd) {
        if ((keihoSibtCd == KeihoSibtCdConstants.CHANGE_GROUND
                || keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                || keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD
                || keihoSibtCd == KeihoSibtCdConstants.MACRO)
                || (keihoSibtCd == KeihoSibtCdConstants.COMM_TROUBLE
                        && (keihoSistCd == KeihoSistCdConstants.SOTI_COMM_ERROR
                                || keihoSistCd == KeihoSistCdConstants.SNMP_COMM_ERROR))) {
            return true;
        }
        return false;
    }
    /**
     * <p>[概 要] 情報転送装置に関係する警報情報であるかどうかを返します。</p>
     * <p>[詳 細] 警報識別ＣＤが「５：通信異常警報」且つ、
     *            警報識別詳細ＣＤが「９：ＲＥ通信異常」の場合にtrueを返却する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別ＣＤ
     * @param keihoSistCd 警報識別詳細ＣＤ
     * @return 情報転送装置に関係する警報情報なら true、そうでなければ false
     */
    protected boolean isXferAlarmInfo(int keihoSibtCd, int keihoSistCd) {
        if (keihoSibtCd == KeihoSibtCdConstants.COMM_TROUBLE
                && keihoSistCd == KeihoSistCdConstants.RE_COMM_ERROR) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットに関係する警報情報であるかどうかを返します。</p>
     * <p>[詳 細] 警報識別ＣＤが「５：通信異常警報」且つ、
     *            警報識別詳細ＣＤが「１０：Ｓ／Ｌ‐Ｕ通信異常」、
     *            「１１：Ｍ／Ｌ‐Ｕ通信異常」、「１２：ＦＵ通信異常」の場合にtrueを返却する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別ＣＤ
     * @param keihoSistCd 警報識別詳細ＣＤ
     * @return 情報転送装置ユニットに関係する警報情報なら true、そうでなければ false
     */
    protected boolean isUnitAlarmInfo(int keihoSibtCd, int keihoSistCd) {
        if (keihoSibtCd == KeihoSibtCdConstants.COMM_TROUBLE
                && (keihoSistCd == KeihoSistCdConstants.SLU_COMM_ERROR
                        || keihoSistCd == KeihoSistCdConstants.MLU_COMM_ERROR
                        || keihoSistCd == KeihoSistCdConstants.FU_COMM_ERROR)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] センタ接続装置に関係する警報情報であるかどうかを返します。</p>
     * <p>[詳 細] 警報識別ＣＤが「５：通信異常警報」且つ、
     *            警報識別詳細ＣＤが「７：基板異常、
     *            ８：ＭＵＲＥ／ＩＭＲＥ通信異常」の場合にtrueを返却する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別ＣＤ
     * @param keihoSistCd 警報識別詳細ＣＤ
     * @return センタ接続装置に関係する警報情報なら true、そうでなければ false
     */
    protected boolean isCenterAlarmInfo(int keihoSibtCd, int keihoSistCd) {
        if (keihoSibtCd == KeihoSibtCdConstants.COMM_TROUBLE
                && (keihoSistCd == KeihoSistCdConstants.BASE_ERROR
                        || keihoSistCd == KeihoSistCdConstants.MURE_COMM_ERROR)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 特異情報編集処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tokuiInput TokuiInfoUmuInputBO  特異情報検索の入力情報ビジネスオブジェクト
     * @return tokuiInfo 特異情報
     * @throws SQLException データベースアクセスエラーの場合
     */
    protected NoticeInfoManageTokuiBO tokuiInfoGet
    (DBConnection conn, TokuiInfoUmuInputBO tokuiInput)
    throws SQLException {

        NoticeInfoManageTokuiBO tokuiInfo = new NoticeInfoManageTokuiBO();
        tokuiInfo.setKeihoTokui(0);

        //ビル特異情報取得
        SelectBillTokuiInfoGetDAO billDAO = new SelectBillTokuiInfoGetDAO(null);
        ArrayList billResult = (ArrayList)billDAO.select(conn, tokuiInput);
        // 取得したビル特異情報を設定する。
        tokuiInfo.setBillTokui(((Integer)billResult.get(0)).intValue());

        //装置特異情報取得
        SelectNoticeInfoTokuiInfoGetDAO sotiDAO = new SelectNoticeInfoTokuiInfoGetDAO(null);
        ArrayList sotiResult = (ArrayList)sotiDAO.select(conn, tokuiInput);
        int sotiCnt = ((Integer)sotiResult.get(0)).intValue();
        // 装置特異情報件数を取得できなかった場合は０を設定する。
        if (sotiCnt == 0) {
            tokuiInfo.setSotiTokui(0);
            // 装置特異情報件数を取得できた場合は１を設定する。
        } else {
            tokuiInfo.setSotiTokui(1);
        }

        // ビル特異情報、又は装置特異情報が取得できた場合
        if (tokuiInfo.getBillTokui() == 1
                || tokuiInfo.getSotiTokui() == 1) {
            // 停電特異情報取得
            SelectPowerfailTokuiInfoGetDAO teidenDAO = new SelectPowerfailTokuiInfoGetDAO(null);
            ArrayList teidenResult = (ArrayList)teidenDAO.select(conn, tokuiInput);
            int teidenCnt = ((Integer)teidenResult.get(0)).intValue();
            // 停電特異情報は警報特異情報として扱う
            // 停電特異情報を取得できた場合は１を設定する。
            if (teidenCnt != 0) {
                tokuiInfo.setKeihoTokui(1);
            }
        }
        // 停電特異情報が存在しなかった場合
        // もしくは、停電特情報取得処理を起動しなかった場合
        if (tokuiInfo.getKeihoTokui() == 0) {
            //警報特異情報取得
            SelectKeihoTokuiInfoGetDAO keihoDAO = new SelectKeihoTokuiInfoGetDAO(null);
            ArrayList keihoResult = (ArrayList)keihoDAO.select(conn, tokuiInput);
            int keihoCnt = ((Integer)keihoResult.get(0)).intValue();
            // 警報特異情報を取得できなかった場合は０を設定する。
            if (keihoCnt == 0) {
                tokuiInfo.setKeihoTokui(0);
                // 警報特異情報を取得できた場合は１を設定する。
            } else {
                tokuiInfo.setKeihoTokui(1);
            }
        }
        // 取得した特異情報を返却する。
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "取得特異情報=" + tokuiInfo.toString());
        }
        return tokuiInfo;
    }

    /**
     * <p>[概 要] システム日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム日付
     */
    protected Timestamp systemDateGet() {

        // システム日時取得
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        format.setLenient(false);
        Date date = format.parse(format.format(new Date()), new ParsePosition(0));
        Timestamp ts = new Timestamp(date.getTime());
        return ts;
    }

    /**
     * <p>[概 要] 指定された分をシステム時間に足します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param minute　分
     * @param ts 　　 時間
     * @return 時間＋分
     */
    // protected Timestamp systemDateAdd(int minute) {
    protected Timestamp systemDateAdd(int minute, Timestamp ts) {

        // CW32-0438SI 変更開始
        // // 現在日時取得
        // Calendar tuchinowTime = Calendar.getInstance();
        // // 日付のフォーマット型を作成
        // SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        // format.setLenient(false);
        //
        // // 次回通知開始時間を取得し、現在日時の分に足しこむ
        // tuchinowTime.add(Calendar.MINUTE, minute);
        // // フォーマット形式を変換
        // Date tuchiTimeDate = tuchinowTime.getTime();
        // Timestamp tuchiTime = new Timestamp(tuchiTimeDate.getTime());

        // 日付のフォーマット型を作成
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        format.setLenient(false);

        //処理開始日時を日付フォーマットにする
        format.parse(format.format(ts), new ParsePosition(0));
        Calendar calendar = format.getCalendar();

        //処理開始日時に繰り返し通知間隔をプラスする
        calendar.add(Calendar.MINUTE, minute);
        Timestamp tuchiTime = new Timestamp(calendar.getTimeInMillis());
        // CW32-0438SI 変更終了

        return tuchiTime;
    }
    /**
     * <p>[概 要] 警報の装置情報を取得します</p>
     * <p>[詳 細] 発生した警報により発行するＳＱＬを変えます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo   アラーム情報ビジネスオブジェクト
     * @return tokuiInfo 特異情報
     * @throws SQLException データベースアクセスエラーの場合
     */
    public EquipinfoGetBO sotiInfoGet(DBConnection conn, EditInfoAlarmBO bo)
        throws SQLException {

        // 警報識別ＣＤ
        int keihoSibtCd = bo.getKeihoSibtCd();
        // 警報識別詳細ＣＤ
        int keihoSistCd = bo.getKeihoSistCd();

        EquipinfoGetBO inBo = new EquipinfoGetBO();
        inBo.setSotiId(bo.getSotiId());
        // 装置Ｅｎより情報を取得する場合
        if (isSotiAlarmInfo(keihoSibtCd, keihoSistCd)) {
            inBo.setNoticeInfoFlg(E_SOTI);
        // 情報転送装置Ｅｎより情報を取得する場合
        } else if (isXferAlarmInfo(keihoSibtCd, keihoSistCd)) {
            inBo.setNoticeInfoFlg(E_XFER);
        // 情報転送装置ユニットＥｎより情報を取得する場合
        } else if (isUnitAlarmInfo(keihoSibtCd, keihoSistCd)) {
            inBo.setNoticeInfoFlg(E_XFERUNIT);
        // センタ接続装置Ｅｎより情報を取得する場合
        } else if (isCenterAlarmInfo(keihoSibtCd, keihoSistCd)) {
            inBo.setNoticeInfoFlg(E_CENTER_DIV);
        }
        inBo.setSotiId(bo.getSotiId());
        SelectNoticeInfoSotiInfoDAO srchDAO = new SelectNoticeInfoSotiInfoDAO(null);
        ArrayList result = (ArrayList)srchDAO.select(conn, inBo);
        EquipinfoGetBO sotiBo = new EquipinfoGetBO();
        if (result.size() != 0) {
            // 取得した装置情報を返却する。
            sotiBo = (EquipinfoGetBO)result.get(0);
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "アラーム通知電文：装置情報=" + sotiBo.toString());
            }
        } else {
            sotiBo = null;
        }

        return sotiBo;
    }

    /**
     * <p>[概 要] アラーム対象警報管理Ｅｎから対象のアラームに基づく警報全てを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param noticeInfoId アラームＩＤ
     * @param className クラス名
     * @throws SQLException SQL例外の場合
     */
    public void deleteAllNoticeInfo(DBConnection conn , long noticeInfoId, String className) throws SQLException {

        String hintSql = "INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_N1) <ks:" + className + ":sel> ";
        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(hintSql);

        WhereClause where = new WhereClause();
        where.clear();
        where.longColumn("A_ALM_ID").equal(noticeInfoId);

        int count = SimpleSQLExecuter.delete(conn, "E_ALM_TAISYO_MGT", where, hint);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "アラーム対象警報削除数【" + count + "】");
        }
    }
}

/*
 * $Log: NoticeInfoCommonBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
