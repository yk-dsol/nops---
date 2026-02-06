package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportbasic;

import java.sql.SQLException;
//CWK2-0018SP 追加開始
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
//CWK2-0018SP 追加終了
import java.util.ArrayList;
//CWK2-0018SP 追加開始
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
//CWK2-0018SP 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0018SP 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0018SP 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0018SP 追加開始
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
//CWK2-0018SP 追加終了
//CWK2-0018SP 削除終了
//import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComItemNameSetDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSisnKaiDAO;
//import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportBasicEntryBC;
//CWK2-0018SP 削除終了
//CWK2-0018SP 追加
import jp.co.ntt_f.ops.common.constants.EKnsaConstants;
//CWK2-0030PT2 削除
//import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
//CWK2-0018SP 追加
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
//CWK2-0030PT2 削除
//import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
//CWK2-0018SP 追加開始
import jp.co.ntt_f.ops.common.constants.JohoSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeReCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
//CWK2-0018SP 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0026MA 追加開始
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
//CWK2-0026MA 追加終了
//CWK2-0018SP 追加開始
// v3_2-16 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
// v3_2-16 追加終了
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
//v2_2-23 削除開始
//import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
//v2_2-23 削除終了
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.TcardUmFlgConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
//CWK2-0018SP 追加終了

//CWK2-0018SP 削除
//import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
//CWK2-0018SP 追加
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportBasicSearchDAO;
//CWK2-0030PT2 追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportEntryInfoBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportEntryInfoSetupBC;
//CWK2-0030PT2 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本登録機能（自動発行用）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/14 CWK2-0039PT 対応。
 *            2006/05/09 CWK2-0018SP 対応。
 *            2006/06/02 CWK2-0080SP 対応。
 *            2006/06/05 CWK2-0030PT2 対応。
 *            2006/06/28 CWK2-0161SP,CWK2-0115PT2 対応。
 *            2006/08/04 CWK2-0028MA 対応。
 *            2006/08/16 CWK2-0098MA 対応。
 *            2007/01/11 v2_2-23 対応。
 *            2007/12/28 v3_2-16 変更。
 *            2008/03/22 CW32-0379SI バグ修正。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 内海 淳 初版
 * @author 2006/05/09 内海 淳 CWK2-0018SP 対応
 * @author 2006/06/02 藤本 勇人 CWK2-0080SP 対応
 * @author 2006/06/05 内海 淳 CWK2-0030PT2 対応
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP,CWK2-0115PT2 対応
 * @author 2006/08/04 藤本 勇人 CWK2-0028MA 対応
 * @author 2006/08/16 内海 淳 CWK2-0098MA 対応
 * @author 2007/01/11 寺下 真理子 v2_2-23 対応
 * @author 2007/12/28 山田 直樹 v3_2-16 変更
 * @author 2008/03/22 井堀 亮佑 CW32-0379SI バグ修正
 */
public class SComSupportBasicEntryAutoBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicEntryAutoBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応基本登録機能（自動発行用）クラス";

    //CWK2-0018SP 追加開始
    /**
     * 東 です。(対応番号の編集に使用します。)
     */
    private static final String EAST = "E";
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * 西 です。(対応番号の編集に使用します。)
     */
    private static final String WEST = "W";
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment("SComSupportBasicEntryAutoBC");
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS =
        DBUtil.createInsHintComment("SComSupportBasicEntryAutoBC");
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment("SComSupportBasicEntryAutoBC");
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * 時分秒初期化。
     */
    public static final String INIT_HHMISS = " 00:00:00.0";
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * デフェルト
     */
    private static final int ZERO = 0;
    //CWK2-0018SP 追加終了

    //CWK2-0030PT2 削除開始
    ////CWK2-0018SP 追加開始
    ///**
    // * SQLエラーメッセージIDです。
    // */
    //private static final String SQL_ERROR = "CZ00101";
    ////CWK2-0018SP 追加終了
    //CWK2-0030PT2 削除終了

    //CWK2-0161SP 追加開始
    /**
     * Oracle重複エラー。
     */
    public static final int ORACLE_DUPLICATE_ERROR_CD = 1;
    //CWK2-0161SP 追加終了

    /**
     * 対応基本の重複エラーのログ です。
     */
    private static final String DUPLICATE_ERROR = "LF15001";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportBasicEntryAutoBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComSupportBasicEntryAutoBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応基本TBLの登録,更新を制御します。</p>
     * <p>[詳 細] 要求種別コードが”登録”の時登録を行い。”更新”のとき更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            //CWK2-0018SP 修正
            //MHH.debug("#####対応基本登録呼び出し(自動発行)START");
            MHH.debug("■■■対応基本登録機能(自動発行)START");
        }

        // リクエストBO
        //CWK2-0018SP 修正
        //SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        EditInfoAlarmBO reqBo = (EditInfoAlarmBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // データコネクション
        DBConnection conn = (DBConnection) componentContext.get(DB_CONNECTION_KEY);

        //CWK2-0018SP 修正開始
        //// 項目編集処理
        //// 監視装置ＩＤに紐付く業拡フラグを取得する。
        //reqBo.setJohokbnCd(getJohoKbn(conn, reqBo));
        //// 履歴ID、名称取得修正
        //getMasterName(conn, reqBo);
        //// 対応者発行者情報コピー(履歴追加時の対応基本と同じ対応者情報を設定する)
        //reqBo.setTaiouNm(reqBo.getTaiouHakkouNm());
        //reqBo.setJisya(reqBo.getTaiouHakkouKnm());
        //reqBo.setJiBmn(reqBo.getTaiouHakkouBnm());
        //
        //// 対応基本登録API呼び出し
        //componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
        //SComSupportBasicEntryBC sComSupportBC = new SComSupportBasicEntryBC(componentContext);
        //sComSupportBC.action();
        try {
            // 対応登録前準備
            // 排他内容クリア
            reqBo.setErrorNaiyoLock(false);

            if (reqBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                if (MHH.isDebug()) {
                    MHH.debug("■■■発生警報■■■");
                }
                // 名称情報の取得を行う。
                //CWK2-0030PT2 修正開始
                //setNameSet(conn, reqBo);
                setNameSet(componentContext, reqBo);
                //CWK2-0030PT2 修正終了

                // 対応基本情報登録
                insertBasic(conn, reqBo);

                // 警報引継ぎフラグ更新処理
                updateKeizokuFlg(conn, reqBo);

                //v2_2-23 削除開始
                //// 対応履歴情報登録
                //insertHistory(conn, reqBo);
                //v2_2-23 削除終了
            } else if (reqBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                if (MHH.isDebug()) {
                    MHH.debug("■■■復旧警報■■■");
                }
                // 復旧警報更新対象情報取得
                long[] lstHuTaiouId = getHuTaiouId(conn, reqBo);

                if (lstHuTaiouId != null && lstHuTaiouId.length > 0) {
                    // 対応基本情報更新処理
                    updateTaiou(conn, reqBo, lstHuTaiouId);
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("□□復旧警報更新対象無し");
                    }
                }
            }
        } finally {
            // 結果情報を返却します。
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, reqBo);
        }
        //CWK2-0018SP 修正終了

        if (MHH.isDebug()) {
            //CWK2-0018SP 修正
            //MHH.debug("#####対応基本登録呼び出し(自動発行)END");
            MHH.debug("■■■対応基本登録機能(自動発行)END");
        }
    }

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 名称情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param context コンテキスト
     * @param reqBo リクエストＢＯ
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    //CWK2-0030PT2 修正開始
    //private void setNameSet(DBConnection conn, EditInfoAlarmBO reqBo)
    //        throws BusinessComponentException {
    private void setNameSet(BusinessComponentContext context, EditInfoAlarmBO reqBo)
            throws BusinessComponentException, EscapeBusinessComponentException {
    //CWK2-0030PT2 修正終了

        //CWK2-0030PT2 修正開始
        //// ビル情報の設定を行う。
        //setBillInfo(conn, reqBo);
        //
        //// 装置情報の設定を行う。
        //setSotiInfo(conn, reqBo);
        //
        //// 資産管理会社情報の設定を行う。
        //setSisnKaiInfo(conn, reqBo);
        //
        //// 資産管理事業所情報の設定を行う。
        //setSisnJgshInfo(conn, reqBo);
        if (reqBo.getSupportEntryInfo() != null) {
            if (MHH.isDebug()) {
                MHH.debug("対応登録情報設定済。【SupportEntryInfoBO ≠ null】");
            }
            return;
        }

        SupportEntryInfoBO supportEntryInfoBO = new SupportEntryInfoBO();
        supportEntryInfoBO.setEigyoRid(reqBo.getEigyoRid());
        supportEntryInfoBO.setScRid(reqBo.getScRid());
        supportEntryInfoBO.setBillRid(reqBo.getBillRid());
        supportEntryInfoBO.setKsouchiRid(reqBo.getKsouchiRid());
        supportEntryInfoBO.setSisnkaiSoRid(reqBo.getSisnkaiSoRid());
        supportEntryInfoBO.setSisnkaiBkRid(reqBo.getSisnkaiBkRid());
        supportEntryInfoBO.setSisnjgshRid(reqBo.getSisnjgshRid());
        // CW32-0379SI追加開始
        supportEntryInfoBO.setSotiId(reqBo.getSotiId());
        supportEntryInfoBO.setKeihousbtCd(reqBo.getKeihousbtCd());
        supportEntryInfoBO.setKeihoSibtCd(reqBo.getKeihoSibtCd());
        supportEntryInfoBO.setKeihoSistCd(reqBo.getKeihoSistCd());
        // CW32-0379SI追加終了
        context.put(SupportEntryInfoBO.REQUEST_MESSAGE_KEY, supportEntryInfoBO);

        SupportEntryInfoSetupBC bc = new SupportEntryInfoSetupBC(context);
        bc.action();

        reqBo.setSupportEntryInfo((SupportEntryInfoBO)context.get(SupportEntryInfoBO.RESPONSE_MESSAGE_KEY));
        //CWK2-0030PT2 修正終了
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 対応番号を編集して返します。</p>
     * <p>[詳 細] 対応番号のフォーマットは以下とおりです。<br>
     * '東西を示す値(WかE)' + '-' + '西暦下二桁' + '-' + 'シーケンス'</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param conn DBコネクション
     * @param req リクエストBO
     * @return 対応番号
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private String getTaiouNo(DBConnection conn, EditInfoAlarmBO req)
            throws BusinessComponentException {

        String strTaiouNo = ""; // DBへ格納する対応番号です。
        String seq = null;
        String hyphen = "-";
        String underscore = "_";
        String strSeq = "";
        Calendar calendar = Calendar.getInstance();

        calendar.setTime(req.getTime());

        int iMM = calendar.get(Calendar.MONTH);
        if (iMM == Calendar.JANUARY
                || iMM == Calendar.FEBRUARY
                || iMM == Calendar.MARCH) {
            // １月～３月までは前年の年度とする。
            calendar.add(Calendar.YEAR, -1);
        }

        if (req.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            // 東の場合
            strTaiouNo = EAST + hyphen +  getYyYear(calendar);
        } else {
            // 西の場合
            strTaiouNo = WEST + hyphen +  getYyYear(calendar);
        }

        try {
            // シーケンス名生成
            strSeq = "A_TAIOU_NO_SEQ";
            // 年度をシーケンス名の後に連結する。
            strSeq = strSeq + underscore + calendar.get(Calendar.YEAR);

            seq = Long.toString(OracleSequenceGenerator.nextLongValue(conn, strSeq));

            strTaiouNo = strTaiouNo + hyphen +  StringUtil.leftPadding(seq, "0", 6);
            if (MHH.isDebug()) {
                MHH.debug("#####登録対象の「対応番号」＝" + strTaiouNo);
            }
            return strTaiouNo;
        } catch (SQLException e) {
            // 例外が発生した場合。
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 現在日付のフォーマットをYYにした文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param calendar カレンダーオブジェクト
     * @return YYフォーマットの現在日付文字列
     */
    private String getYyYear(Calendar calendar) {

        String yyYear = null;
        // 西暦の下二桁を取得します。
        // SimpleDateFormatクラスのオブジェクトを生成
        SimpleDateFormat yyFormat = new SimpleDateFormat("yy");
        yyYear = (String)yyFormat.format(calendar.getTime());
        return yyYear;
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 対応基本情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @param selectMode 検索モード 1:当日 2:前日
     * @return 登録結果
     * @throws BusinessComponentException ロジック例外
     */
    private List getTaiouKihon(DBConnection conn, EditInfoAlarmBO reqBo, int selectMode)
            throws BusinessComponentException {

        // 対応基本TBLのレコード存在チェックを行うDAO
        SupportBasicSearchDAO selDao = new SupportBasicSearchDAO();
        List returnRslt = null;

        try {
            if (selectMode == 1) {
                returnRslt = (ArrayList)selDao.select(conn, reqBo);
            } else {
                returnRslt = (ArrayList)selDao.selectMikanryo(conn, reqBo);
            }
        } catch (SQLException e) {
            // 例外が発生した場合。
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return returnRslt;
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 対応基本の登録(SQLの実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @return 登録結果件数
     * @throws BusinessComponentException ロジック例外
     * @throws EscapeBusinessComponentException 対応基本重複時にthrow
     */
    private int insertBasic(DBConnection conn, EditInfoAlarmBO reqBo)
//CWK2-0161SP 修正開始
//            throws BusinessComponentException {
              throws BusinessComponentException, EscapeBusinessComponentException {
//CWK2-0161SP 修正終了

        if (MHH.isDebug()) {
            MHH.debug("■対応基本基本(SQL実行) START");
        }

        int count = 0; // 登録結果件数

        try {
            // 対応IDを取得します。
            // CWK2-0161SP 修正開始
            //reqBo.setTaiouId(OracleSequenceGenerator.nextLongValue(conn, "A_TAIOU_ID_SEQ"));
            reqBo.setTaiouIdTmp(OracleSequenceGenerator.nextLongValue(conn, "A_TAIOU_ID_SEQ"));
            // CWK2-0161SP 修正終了
            // 対応番号を取得します。
            String taiouNo = getTaiouNo(conn, reqBo);

            InsertClause insClause = new InsertClause();
            // ヒント句の設定
            HintClause hintClauseIns = new HintClause();
            hintClauseIns.clear();
            hintClauseIns.setComment(HINT_INS);

            insClause.clear();
            insClause.timestampColumn("A_HATU_DT").setValue(reqBo.getTime());
            // CWK2-0161SP 修正開始
            //insClause.longColumn("A_TAIOU_ID").setValue(reqBo.getTaiouId());
            insClause.longColumn("A_TAIOU_ID").setValue(reqBo.getTaiouIdTmp());
            // CWK2-0161SP 修正終了
            insClause.stringColumn("A_TAIOU_NO").setValue(taiouNo);
            insClause.intColumn("A_JOHOSBT_CD").setValue(JohosbtCdConstants.ALARM);
            //CWK2-0030PT2 修正開始
            //insClause.intColumn("A_JOHOKBN_CD").setValue(reqBo.getJohoKbnCd());
            if (reqBo.getSupportEntryInfo() != null) {
                // CWK2-0028MA 修正開始
                //insClause.intColumn("A_JOHOKBN_CD").setValue(reqBo.getSupportEntryInfo().getJohoKbnCd());
                int wkGyoukakuFlg;
                if (KeihouSbtCdConstants.POWER_FAILURE == reqBo.getKeihousbtCd()) {
                    // 停電警報の場合、ビルの業拡用組織フラグで判定する。
                    wkGyoukakuFlg = reqBo.getSupportEntryInfo().getGyoukakuFlgBill();
                } else {
                    // 停電警報以外の場合、装置の業拡用組織フラグで判定する。
                    wkGyoukakuFlg = reqBo.getSupportEntryInfo().getGyoukakuFlgSoti();
                }
                // 業拡判定
                if (wkGyoukakuFlg == GyoukakuFlgConstants.FLAG_ON) {
                    insClause.intColumn("A_JOHOKBN_CD").setValue(JohoKbnCdConstants.EXBIZ_MONITOR_ON);
                } else {
                    insClause.intColumn("A_JOHOKBN_CD").setValue(JohoKbnCdConstants.BL_MONITOR_ON);
                }
                // CWK2-0028MA 修正終了
            }
            //CWK2-0030PT2 修正終了
            insClause.intColumn("A_TAIOU_JYOUTAI").setValue(TaiouJyoutaiCdConstants.YET);
            insClause.intColumn("A_TAIOCYU_FLG").setValue(TaiocyuFlgConstants.FLG_BEFORE);
            insClause.intColumn("A_TCARD_UM_FLG").setValue(TcardUmFlgConstants.FLAG_OFF);
            insClause.intColumn("A_TAIOU_YUSEN_CD").setValue(reqBo.getTaiouYusenCd());
            insClause.intColumn("A_JOHOSBT_FLG").setValue(JohoSbtFlgConstants.FLAG_OFF);
            //CWK2-0098MA 修正開始
            //insClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.ON);
            insClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.OFF);
            //CWK2-0098MA 修正終了
            // v3_2-16 変更開始
            //insClause.intColumn("A_OPC_HYOUJI_FLG").setValue(OpcHyoujiFlgConstants.HIHYOUJI);
            // 警報種別、警報識別、警報識別詳細より、ＯＰＣ表示区分の設定値を判定する。
            if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                    && reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                    && ((reqBo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX)
                     || (reqBo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MIN)))
            {
                // ＯＰＣ表示区分に”非表示”を設定する。
                insClause.intColumn("A_OPC_HYOUJI_FLG").setValue(OpcHyoujiFlgConstants.HIHYOUJI);
            } else {
                // ＯＰＣ表示区分に”表示”を設定する。
                insClause.intColumn("A_OPC_HYOUJI_FLG").setValue(OpcHyoujiFlgConstants.HYOUJI);
            }
            // v3_2-16 変更終了
            insClause.stringColumn("A_USER_ID").setValue(reqBo.getUserId());
            insClause.stringColumn("A_TAIOU_HAKKOU_NM").setValue(reqBo.getUserId());

            insClause.timestampColumn("A_TAIOU_HAKKOU_MDT").setSysdate();

            insClause.intColumn("A_SITEN_CD").setValue(reqBo.getSitenCd());
            insClause.longColumn("A_SITEN_RID").setValue(reqBo.getSitenRid());
            insClause.intColumn("A_EIGYO_CD").setValue(reqBo.getEigyoCd());
            insClause.longColumn("A_EIGYO_RID").setValue(reqBo.getEigyoRid());
            insClause.intColumn("A_SC_CD").setValue(reqBo.getScCd());
            insClause.longColumn("A_SC_RID").setValue(reqBo.getScRid());
            insClause.stringColumn("A_BILL_ID").setValue(reqBo.getBillId());
            insClause.longColumn("A_BILL_RID").setValue(reqBo.getBillRid());
            //CWK2-0030PT2 修正開始
            //insClause.stringColumn("A_BILL_TA_NM").setValue(reqBo.getBillNm());
            if (reqBo.getSupportEntryInfo() != null) {
                insClause.stringColumn("A_BILL_TA_NM").setValue(reqBo.getSupportEntryInfo().getBillNm());
            }
            //CWK2-0030PT2 修正終了
            insClause.intColumn("A_FLOOR_CD").setValue(reqBo.getFloorCd());
            insClause.stringColumn("A_FLOOR_TA_NM").setValue(reqBo.getFloorNm());
            insClause.intColumn("A_TAIOU_SOTISBT_CD").setValue(TaiouSotiSbtCdConstants.E_SOTI);
            insClause.stringColumn("A_SOTI_ID").setValue(reqBo.getSotiId());
            insClause.longColumn("A_KSOUCHI_RID").setValue(reqBo.getKsouchiRid());
            //CWK2-0030PT2 修正開始
            //insClause.stringColumn("A_TAIOU_SOT_NM").setValue(reqBo.getTaiouSotNm());
            //insClause.stringColumn("A_SOT_NM2").setValue(reqBo.getSotNm2());
            //if (reqBo.getGoki() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_GOKI").setValue(reqBo.getGoki());
            //}
            if (reqBo.getSupportEntryInfo() != null) {
                insClause.stringColumn("A_TAIOU_SOT_NM").setValue(reqBo.getSupportEntryInfo().getTaiouSotNm());
                insClause.stringColumn("A_SOT_NM2").setValue(reqBo.getSupportEntryInfo().getSotNm2());
                if (reqBo.getSupportEntryInfo().getGoki() != NullValueConstants.INT_NULL) {
                    insClause.intColumn("A_GOKI").setValue(reqBo.getSupportEntryInfo().getGoki());
                }
            }
            //CWK2-0030PT2 修正終了
            if (reqBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
                insClause.longColumn("A_SISNKAI_BK_RID").setValue(reqBo.getSisnkaiBkRid());
            }
            if (reqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_SISNKAI_SOTA_CD").setValue(reqBo.getSisnkaiSoCd());
            }
            if (reqBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
                insClause.longColumn("A_SISNKAI_SO_RID").setValue(reqBo.getSisnkaiSoRid());
            }
            //CWK2-0030PT2 修正開始
            //insClause.stringColumn("A_SISNKAI_TA_NM").setValue(reqBo.getSisnkaiTaNm());
            if (reqBo.getSupportEntryInfo() != null) {
                insClause.stringColumn("A_SISNKAI_TA_NM").setValue(reqBo.getSupportEntryInfo().getSisnkaiTaNm());
            }
            //CWK2-0030PT2 修正終了
            if (reqBo.getSisnjghbCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_SISNJGHB_CD").setValue(reqBo.getSisnjghbCd());
            }
            if (reqBo.getSisnjgbuCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_SISNJGBU_CD").setValue(reqBo.getSisnjgbuCd());
            }
            if (reqBo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_SISNJGSH_CD").setValue(reqBo.getSisnjgshCd());
            }
            if (reqBo.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
                insClause.longColumn("A_SISNJGSH_RID").setValue(reqBo.getSisnjgshRid());
            }
            //CWK2-0030PT2 修正開始
            //insClause.stringColumn("A_SISNJGSH_NM").setValue(reqBo.getSisnjgshNm());
            if (reqBo.getSupportEntryInfo() != null) {
                insClause.stringColumn("A_SISNJGSH_NM").setValue(reqBo.getSupportEntryInfo().getSisnjgshNm());
            }
            //CWK2-0030PT2 修正終了
            if (reqBo.getUnitSu() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_UNIT_SU").setValue(reqBo.getUnitSu());
            }
            if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_KEIHODT_HA_SBT").setValue(reqBo.getKeihodtSbt());
            }
            insClause.longColumn("A_KEIHO_ID").setValue(reqBo.getKeihoId());
            if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_KEIHOU_CD").setValue(reqBo.getKeihouCd());
            }
            insClause.stringColumn("A_KEIHOU_TA_NM").setValue(reqBo.getKeihouNm());
            if (reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_KEIHOUSBT_CD").setValue(reqBo.getKeihousbtCd());
            }
            insClause.stringColumn("A_KEIHOUSBT_NM").setValue(reqBo.getKeihousbtNm());
            if (reqBo.getKeihoSibtCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_KEIHO_SIBT_CD").setValue(reqBo.getKeihoSibtCd());
            }
            if (reqBo.getKeihoSistCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_KEIHO_SIST_CD").setValue(reqBo.getKeihoSistCd());
            }
            if (reqBo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_TAIOUBUNRUI_CD").setValue(reqBo.getTaioubunruiCd());
            }
            insClause.stringColumn("A_TAIOUBUNRUI_NM").setValue(reqBo.getTaioubunruiNm());
            // CWK2-0115PT2 修正開始
            // insClause.intColumn("A_TOKUTEI_FLG").setValue(ZERO);
            if (reqBo.getSupportEntryInfo() != null
                    && reqBo.getSupportEntryInfo().getTokuteiFlg() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_TOKUTEI_FLG").setValue(reqBo.getSupportEntryInfo().getTokuteiFlg());
            } else {
                insClause.intColumn("A_TOKUTEI_FLG").setValue(ZERO);
            }
            // CWK2-0115PT2 修正終了
            insClause.intColumn("A_ZEROHOU_CD").setValue(ZerohouCdConstants.YET);
            insClause.intColumn("A_ZEROHOU_SU").setValue(ZERO);
            insClause.intColumn("A_ZEROHOU_E").setValue(ZERO);
            insClause.intColumn("A_REN_DEN_CD").setValue(RenDenCdConstants.YET);
            insClause.intColumn("A_KAKETUKE_RE_CD").setValue(KaketukeReCdConstants.YET);
            insClause.intColumn("A_KAKETUKE_CD").setValue(KaketukeCdConstants.YET);
            insClause.intColumn("A_SYUURI_CD").setValue(SyuuriCdConstants.YET);
            insClause.intColumn("A_EKNSA_CD").setValue(EKnsaConstants.YET);
            insClause.intColumn("A_REN_END_CD").setValue(RenEndCdConstants.YET);
            insClause.intColumn("A_REN_END_E").setValue(ZERO);
            insClause.intColumn("A_SC_HIKITUGI_FLG").setValue(ZERO);

            if (reqBo.getKyoyuFlg() != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_KYOYU_FLG").setValue(reqBo.getKyoyuFlg());
            } else {
                insClause.intColumn("A_KYOYU_FLG").setValue(ZERO);
            }
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getUserId());

            // ユニークインデックスの発生日をセットします。
            // 年月日以外の部分を切り捨てて（初期化して）、再度Timestamp型に修正します。
            String strNowDt = reqBo.getTime().toString();
            insClause.timestampColumn("A_HATU_YMD").
                setValue(Timestamp.valueOf(strNowDt.substring(0, 10) + INIT_HHMISS));

            // ユニークインデックスのパターンＣＤを設定します。
            //CWK2-0030PT2 修正開始
            //insClause.intColumn("A_MNGUNIT_CD").
            //    setValue(editPtn(reqBo.getJohoKbnCd(), reqBo.getTaiouYusenCd(), reqBo.getKeihousbtCd()));
            insClause.intColumn("A_MNGUNIT_CD").
                setValue(editPtn(reqBo.getTaiouYusenCd(), reqBo.getKeihousbtCd()));
            //CWK2-0030PT2 修正終了

            // ユニークインデックスの対象ＩＤを設定（監視装置ＩＤ）します。
            //CWK2-0080PT2 修正開始
            //insClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getSotiId());
            if (KeihouSbtCdConstants.POWER_FAILURE == reqBo.getKeihousbtCd()) {
                // 停電の場合はビルＩＤを設定
                insClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getBillId());
            } else {
                // 停電以外の場合は装置ＩＤを設定
                insClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getSotiId());
            }
            //CWK2-0080PT2 修正終了

            // 処理実行
            count = SimpleSQLExecuter.insert(conn, "E_TAIOU", insClause, hintClauseIns);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□対応基本登録(SQL実行)登録異常");
            }
            //CWK2-0161SP 追加開始
            if (e.getErrorCode() == ORACLE_DUPLICATE_ERROR_CD) {
                if (MHH.isDebug()) {
                    MHH.debug("警報ＩＤ（" + reqBo.getKeihoId() + "）の対応はすでに作成されていたため発行処理をキャンセルします。");
                }
                String [] bindMsg = {"E_TAIOU"};
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId(DUPLICATE_ERROR);
                logHelper.setMessageValues(bindMsg);
                logHelper.setException(e);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            //CWK2-0161SP 追加終了
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■対応基本登録(SQL実行) END(" + count + ")");
        }
        return count;
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 警報引継ぎフラグ更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void updateKeizokuFlg(DBConnection conn, EditInfoAlarmBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■警報引継ぎフラグ更新処理START");
        }

        long taiouId = NullValueConstants.LONG_NULL;
        List lstRslt = getTaiouKihon(conn, reqBo, 2);
        if (lstRslt != null && lstRslt.size() > 0) {
            taiouId = Long.parseLong(((HashMap)lstRslt.get(0)).get("A_TAIOU_ID").toString());

            // 更新値
            UpdateClause updClause = new UpdateClause();
            WhereClause where = new WhereClause();

            // ヒント句の設定
            HintClause hintClauseUpd = new HintClause();
            hintClauseUpd.clear();
            hintClauseUpd.setComment(HINT_UPD);

            updClause.clear();
            where.clear();
            updClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.OFF);
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getUserId());
            // 検索条件
            where.longColumn("A_TAIOU_ID").equal(taiouId);

            try {
                // 処理実行
                SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);
            } catch (SQLException e) {
                // データベース異常
                if (MHH.isDebug()) {
                    MHH.debug("□警報引継ぎフラグ更新異常");
                }
                if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    // 排他エラー
                    reqBo.setErrorNaiyoLock(true);
                }
                throw new BusinessComponentException(e.getMessage(), e);
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("□前日データ無し");
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("■警報引継ぎフラグ更新処理END");
        }
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] パターンＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param taiouYusenCd 対応優先ＣＤ
     * @param keihousbtCd 警報種別ＣＤ
     * @return パターンＣＤ
     */
    //CWK2-0030PT2 修正開始
    //private int editPtn(int johokbnCd, int taiouYusenCd, int keihousbtCd) {
    private int editPtn(int taiouYusenCd, int keihousbtCd) {
    //CWK2-0030PT2 修正終了

        int mngunitCd = 1;

        //CWK2-0030PT2 修正開始
        //// 情報区分ＣＤが監視装置の場合
        //if (JohoKbnCdConstants.BL_MONITOR_ON == johokbnCd
        //    || JohoKbnCdConstants.EXBIZ_MONITOR_ON == johokbnCd) {
        //    // 対応優先ＣＤが２（保全）の場合
        //    if (TaiouYusenCdConstants.PRESERVATION == taiouYusenCd) {
        //        mngunitCd = 2;
        //    // 対応優先ＣＤが２（保全）以外の場合
        //    } else {
        //        // 警報種別ＣＤが停電の場合
        //        if (KeihouSbtCdConstants.POWER_FAILURE == keihousbtCd) {
        //            mngunitCd = 3;
        //        // 警報種別ＣＤが停電以外の場合
        //        } else {
        //            mngunitCd = 4;
        //        }
        //    }
        //}
        // 対応優先ＣＤが２（保全）の場合
        if (TaiouYusenCdConstants.PRESERVATION == taiouYusenCd) {
            mngunitCd = 2;
        // 対応優先ＣＤが２（保全）以外の場合
        } else {
            // 警報種別ＣＤが停電の場合
            if (KeihouSbtCdConstants.POWER_FAILURE == keihousbtCd) {
                mngunitCd = 3;
            // 警報種別ＣＤが停電以外の場合
            } else {
                mngunitCd = 4;
            }
        }
        //CWK2-0030PT2 修正終了

        return mngunitCd;
    }
    //CWK2-0018SP 追加終了

    ////CWK2-0019SP 追加開始
    /**
     * <p>[概 要] 対応履歴の登録(SQL実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。
     *            v2_2-23対応により削除。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @return 登録結果件数
     * @throws BusinessComponentException コンポーネント実行例外
     */
    //private int insertHistory(DBConnection conn, EditInfoAlarmBO reqBo)
    //        throws BusinessComponentException {

        //if (MHH.isDebug()) {
        //    MHH.debug("■対応履歴登録(SQL実行) START");
        //}

        //// 登録値
        //InsertClause insClause = new InsertClause();
        //int count = 0; // 登録結果件数
        //// ヒント句の設定
        //HintClause hintClauseIns = new HintClause();
        //hintClauseIns.clear();
        //hintClauseIns.setComment(HINT_INS);

        //try {
            //long taioRId = OracleSequenceGenerator.nextLongValue(conn, "A_TAIOU_RID_SEQ");

            //insClause.clear();
            //insClause.longColumn("A_TAIOU_RID").setValue(taioRId);
            //// CWK2-0161SP 修正開始
            ////insClause.longColumn("A_TAIOU_ID").setValue(reqBo.getTaiouId());
            //insClause.longColumn("A_TAIOU_ID").setValue(reqBo.getTaiouIdTmp());
            //// CWK2-0161SP 修正終了

            //// 現在日付の取得
            //Calendar calendar = Calendar.getInstance();
            //Timestamp now = new Timestamp(calendar.getTimeInMillis());

            //insClause.timestampColumn("A_TAIOU_MDT").setValue(reqBo.getTime());
            //insClause.intColumn("A_TAIOU_KBN").setValue(TaiouKbnConstants.ALARM_GEN);
            //insClause.stringColumn("A_USER_ID").setValue(reqBo.getUserId());
            //insClause.stringColumn("A_TAIOU_NM").setValue(reqBo.getUserId());
            //insClause.timestampColumn("A_REC_TIMESTAMP").setValue(now);
            //insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getUserId());
            //if (reqBo.getUnitSu() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_UNIT_SU").setValue(reqBo.getUnitSu());
            //}
            //insClause.intColumn("A_HE_HU_FLG").setValue(reqBo.getHeHuFlg());
            //if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KEIHOU_CD").setValue(reqBo.getKeihouCd());
            //}
            //insClause.stringColumn("A_KEIHOU_TA_NM").setValue(reqBo.getKeihouNm());
            //if (reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KEIHOUSBT_CD").setValue(reqBo.getKeihousbtCd());
            //}
            //insClause.stringColumn("A_KEIHOUSBT_NM").setValue(reqBo.getKeihousbtNm());
            //if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KEIHODT_SBT").setValue(reqBo.getKeihodtSbt());
            //}
            //if (reqBo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_TAIOUBUNRUI_CD").setValue(reqBo.getTaioubunruiCd());
            //}
            //insClause.stringColumn("A_TAIOUBUNRUI_NM").setValue(reqBo.getTaioubunruiNm());
            //if (reqBo.getKeihoSibtCd() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KEIHO_SIBT_CD").setValue(reqBo.getKeihoSibtCd());
            //}
            //if (reqBo.getKeihoSistCd() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KEIHO_SIST_CD").setValue(reqBo.getKeihoSistCd());
            //}
            //if (reqBo.getKyoyuFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KYOYU_FLG").setValue(reqBo.getKyoyuFlg());
            //} else {
            //    insClause.intColumn("A_KYOYU_FLG").setValue(ZERO);
            //}
            //insClause.intColumn("A_SITEN_CD").setValue(reqBo.getSitenCd());
            //insClause.longColumn("A_SITEN_RID").setValue(reqBo.getSitenRid());
            //insClause.intColumn("A_EIGYO_CD").setValue(reqBo.getEigyoCd());
            //insClause.longColumn("A_EIGYO_RID").setValue(reqBo.getEigyoRid());
            //insClause.intColumn("A_SC_CD").setValue(reqBo.getScCd());
            //insClause.longColumn("A_SC_RID").setValue(reqBo.getScRid());
            //insClause.stringColumn("A_BILL_ID").setValue(reqBo.getBillId());
            //insClause.longColumn("A_BILL_RID").setValue(reqBo.getBillRid());
            ////CWK2-0030PT2 修正開始
            ////insClause.stringColumn("A_BILL_TA_NM").setValue(reqBo.getBillNm());
            //if (reqBo.getSupportEntryInfo() != null) {
            //    insClause.stringColumn("A_BILL_TA_NM").setValue(reqBo.getSupportEntryInfo().getBillNm());
            //}
            ////CWK2-0030PT2 修正終了
            //insClause.intColumn("A_FLOOR_CD").setValue(reqBo.getFloorCd());
            //insClause.stringColumn("A_FLOOR_TA_NM").setValue(reqBo.getFloorNm());
            //insClause.intColumn("A_TAIOU_SOTISBT_CD").setValue(TaiouSotiSbtCdConstants.E_SOTI);
            //insClause.stringColumn("A_SOTI_ID").setValue(reqBo.getSotiId());
            //insClause.longColumn("A_KSOUCHI_RID").setValue(reqBo.getKsouchiRid());
            ////CWK2-0030PT2 修正開始
            ////insClause.stringColumn("A_TAIOU_SOT_NM").setValue(reqBo.getTaiouSotNm());
            ////insClause.stringColumn("A_SOT_NM2").setValue(reqBo.getSotNm2());
            ////if (reqBo.getGoki() != NullValueConstants.INT_NULL) {
            ////    insClause.intColumn("A_GOKI").setValue(reqBo.getGoki());
            ////}
            //if (reqBo.getSupportEntryInfo() != null) {
            //    insClause.stringColumn("A_TAIOU_SOT_NM").setValue(reqBo.getSupportEntryInfo().getTaiouSotNm());
            //    insClause.stringColumn("A_SOT_NM2").setValue(reqBo.getSupportEntryInfo().getSotNm2());
            //    if (reqBo.getSupportEntryInfo().getGoki() != NullValueConstants.INT_NULL) {
            //        insClause.intColumn("A_GOKI").setValue(reqBo.getSupportEntryInfo().getGoki());
            //    }
            //}
            ////CWK2-0030PT2 修正終了
            //if (reqBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
            //    insClause.longColumn("A_SISNKAI_BK_RID").setValue(reqBo.getSisnkaiBkRid());
            //}
            //if (reqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_SISNKAI_SOTA_CD").setValue(reqBo.getSisnkaiSoCd());
            //}
            //if (reqBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
            //    insClause.longColumn("A_SISNKAI_SO_RID").setValue(reqBo.getSisnkaiSoRid());
            //}
            ////CWK2-0030PT2 修正開始
            ////insClause.stringColumn("A_SISNKAI_TA_NM").setValue(reqBo.getSisnkaiTaNm());
            //if (reqBo.getSupportEntryInfo() != null) {
            //    insClause.stringColumn("A_SISNKAI_TA_NM").setValue(reqBo.getSupportEntryInfo().getSisnkaiTaNm());
            //}
            ////CWK2-0030PT2 修正終了
            //if (reqBo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_SISNJGSH_CD").setValue(reqBo.getSisnjgshCd());
            //}
            //if (reqBo.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
            //    insClause.longColumn("A_SISNJGSH_RID").setValue(reqBo.getSisnjgshRid());
            //}
            ////CWK2-0030PT2 修正開始
            ////insClause.stringColumn("A_SISNJGSH_NM").setValue(reqBo.getSisnjgshNm());
            //if (reqBo.getSupportEntryInfo() != null) {
            //    insClause.stringColumn("A_SISNJGSH_NM").setValue(reqBo.getSupportEntryInfo().getSisnjgshNm());
            //}
            ////CWK2-0030PT2 修正終了
            //if (reqBo.getTidenmskFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_TIDENMSK_FLG").setValue(reqBo.getTidenmskFlg());
            //}
            //if (reqBo.getTidenmskcFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_TIDENMSKC_FLG").setValue(reqBo.getTidenmskcFlg());
            //}
            //if (reqBo.getKeihoMskFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KEIHO_MSK_FLG").setValue(reqBo.getKeihoMskFlg());
            //}
            //if (reqBo.getKeihoMskcFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_KEIHO_MSKC_FLG").setValue(reqBo.getKeihoMskcFlg());
            //}
            //if (reqBo.getBkeiFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_BKEI_FLG").setValue(reqBo.getBkeiFlg());
            //}
            //if (reqBo.getSinsetuFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_SINSETU_FLG").setValue(reqBo.getSinsetuFlg());
            //}
            //if (reqBo.getResikenFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_RESIKEN_FLG").setValue(reqBo.getResikenFlg());
            //}
            //if (reqBo.getSikenFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_SIKEN_FLG").setValue(reqBo.getSikenFlg());
            //}
            //if (reqBo.getEnsikenFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_ENSIKEN_FLG").setValue(reqBo.getEnsikenFlg());
            //}
            //if (reqBo.getTushincFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_TUSHINC_FLG").setValue(reqBo.getTushincFlg());
            //}
            //if (reqBo.getHoudenFlg() != NullValueConstants.INT_NULL) {
            //    insClause.intColumn("A_HOUDEN_FLG").setValue(reqBo.getHoudenFlg());
            //}
            //// CWK2-0115PT2 追加開始
            //if (reqBo.getKeisokuGid() != NullValueConstants.LONG_NULL) {
            //    insClause.longColumn("A_KEISOKU_GID").setValue(reqBo.getKeisokuGid());
            //}
            //// CWK2-0115PT2 追加終了

            //count = SimpleSQLExecuter.insert(conn, "E_TAIOUR", insClause, hintClauseIns);
        //} catch (SQLException e) {
            //if (MHH.isDebug()) {
            //    MHH.debug("□対応履歴基本(SQL実行)登録異常");
            //}
            //// データベース異常
            //throw new BusinessComponentException(e.getMessage(), e);
        //}

        //if (MHH.isDebug()) {
        //    MHH.debug("■対応履歴登録(SQL実行) END (" + count + ")");
        //}
        //return count;
    //}
    ////CWK2-0018SP 追加終了    

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 復旧警報の対象対応基本情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @return 対応基本ＩＤ
     * @throws BusinessComponentException ロジック例外
     */
    private long[] getHuTaiouId(DBConnection conn, EditInfoAlarmBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("#####対応履歴取得処理(SQL実行) START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        hintClauseSel.setAccessPath("INDEX(E_TAIOU E_TAIOU_N6)");
        List lstWork = new ArrayList();
        Map workRslt = null;
        long[] lngReturn = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_TAIOU_ID");

            // 検索条件
            where.longColumn("A_KEIHO_ID").equal(reqBo.getHAKeihoId());
            where.timestampColumn("A_HUKU_DT").isNull();
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                lstWork.add(workRslt.get("A_TAIOU_ID"));
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (lstWork.size() == 0) {
            return null;
        }
        lngReturn = new long[lstWork.size()];
        for (int i = 0; i < lstWork.size(); i++) {
            lngReturn[i] = Long.parseLong(lstWork.get(i).toString());
        }
        return lngReturn;
    }
    //CWK2-0018SP 追加終了

    //CWK2-0030PT2 削除開始
    ////CWK2-0018SP 追加開始
    ///**
    // * <p>[概 要] ビル情報の取得処理を行います。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0018SP対応により追加。</p>
    // * @param conn DBコネクション
    // * @param reqBo 登録情報
    // * @throws BusinessComponentException ロジック例外
    // */
    //private void setBillInfo(DBConnection conn, EditInfoAlarmBO reqBo)
    //        throws BusinessComponentException {
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■ビル情報取得処理 START");
    //    }
    //
    //    SelectClause selClause = new SelectClause();
    //    WhereClause where = new WhereClause();
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT_SEL);
    //    Map workRslt = null;
    //
    //    try {
    //        selClause.clear();
    //        where.clear();
    //        // 項目
    //        selClause.setDistinct(true);
    //
    //        selClause.column("A_BILL_NM");
    //
    //        // 検索条件
    //        where.longColumn("A_BILL_RID").equal(reqBo.getBillRid());
    //        // 処理実行
    //        Iterator it =
    //            SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause, where, hintClauseSel).iterator();
    //
    //        while (it.hasNext()) {
    //            // 検索結果レコードをMAPに格納
    //            workRslt = (HashMap)it.next();
    //            reqBo.setBillNm(workRslt.get("A_BILL_NM").toString());
    //        }
    //    } catch (SQLException e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("□□ビル情報取得処理異常");
    //        }
    //        // データベース異常
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■ビル情報取得処理 END");
    //    }
    //}
    ////CWK2-0018SP 追加終了
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ////CWK2-0018SP 追加開始
    ///**
    // * <p>[概 要] 装置情報の取得処理を行います。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0018SP対応により追加。</p>
    // * @param conn DBコネクション
    // * @param reqBo 登録情報
    // * @throws BusinessComponentException ロジック例外
    // */
    //private void setSotiInfo(DBConnection conn, EditInfoAlarmBO reqBo)
    //        throws BusinessComponentException {
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■装置情報取得処理 START");
    //    }
    //
    //    SelectClause selClause = new SelectClause();
    //    WhereClause where = new WhereClause();
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT_SEL);
    //    Map workRslt = null;
    //
    //    try {
    //        selClause.clear();
    //        where.clear();
    //        // 項目
    //        selClause.setDistinct(true);
    //
    //        selClause.column("A_SOT_NM1");
    //        selClause.column("A_SOT_NM2");
    //        selClause.column("A_GOKI");
    //
    //        // 検索条件
    //        where.longColumn("A_KSOUCHI_RID").equal(reqBo.getKsouchiRid());
    //        // 処理実行
    //        Iterator it =
    //            SimpleSQLExecuter.select(conn, "E_SOTI", selClause, where, hintClauseSel).iterator();
    //
    //        while (it.hasNext()) {
    //            // 検索結果レコードをMAPに格納
    //            workRslt = (HashMap)it.next();
    //            reqBo.setTaiouSotNm(workRslt.get("A_SOT_NM1").toString());
    //            //CWK2-0080SP 修正開始
    //            //reqBo.setSotNm2(workRslt.get("A_SOT_NM2").toString());
    //            if (workRslt.get("A_SOT_NM2") == null) {
    //                reqBo.setSotNm2(null);
    //            } else {
    //                reqBo.setSotNm2(workRslt.get("A_SOT_NM2").toString());
    //            }
    //            //CWK2-0080SP 修正終了
    //            reqBo.setGoki(Integer.parseInt(workRslt.get("A_GOKI").toString()));
    //        }
    //    } catch (SQLException e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("□□装置情報取得処理異常");
    //        }
    //        // データベース異常
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■装置情報取得処理 END");
    //    }
    //}
    ////CWK2-0018SP 追加終了
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ////CWK2-0018SP 追加開始
    ///**
    // * <p>[概 要] 資産管理会社情報の取得処理を行います。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0018SP対応により追加。</p>
    // * @param conn DBコネクション
    // * @param reqBo 登録情報
    // * @throws BusinessComponentException ロジック例外
    // */
    //private void setSisnKaiInfo(DBConnection conn, EditInfoAlarmBO reqBo)
    //        throws BusinessComponentException {
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■資産管理会社情報取得処理 START");
    //    }
    //
    //    SelectClause selClause = new SelectClause();
    //    WhereClause where = new WhereClause();
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT_SEL);
    //    Map workRslt = null;
    //
    //    try {
    //        selClause.clear();
    //        where.clear();
    //        // 項目
    //        selClause.setDistinct(true);
    //
    //        selClause.column("A_SISNKAI_NM");
    //        selClause.column("A_GYK_FLG");
    //
    //        // 検索条件
    //        where.longColumn("A_SISNKAI_RID").equal(reqBo.getSisnkaiSoRid());
    //        // 処理実行
    //        Iterator it =
    //            SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause, where, hintClauseSel).iterator();
    //
    //        while (it.hasNext()) {
    //            // 検索結果レコードをMAPに格納
    //            workRslt = (HashMap)it.next();
    //            reqBo.setSisnkaiTaNm(workRslt.get("A_SISNKAI_NM").toString());
    //            if (Integer.parseInt(workRslt.get("A_GYK_FLG").toString())
    //                    == GyoukakuFlgConstants.FLAG_ON) {
    //                reqBo.setJohoKbnCd(JohoKbnCdConstants.EXBIZ_MONITOR_ON);
    //            } else if (Integer.parseInt(workRslt.get("A_GYK_FLG").toString())
    //                    == GyoukakuFlgConstants.FLAG_OFF) {
    //                reqBo.setJohoKbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
    //            }
    //        }
    //    } catch (SQLException e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("□□資産管理会社情報取得処理異常");
    //        }
    //        // データベース異常
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■資産管理会社情報取得処理 END");
    //    }
    //}
    ////CWK2-0018SP 追加終了
    //CWK2-0030PT2 削除終了

    //CWK2-0030PT2 削除開始
    ////CWK2-0018SP 追加開始
    ///**
    // * <p>[概 要] 資産管理事業所情報の取得処理を行います。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0018SP対応により追加。</p>
    // * @param conn DBコネクション
    // * @param reqBo 登録情報
    // * @throws BusinessComponentException ロジック例外
    // */
    //private void setSisnJgshInfo(DBConnection conn, EditInfoAlarmBO reqBo)
    //        throws BusinessComponentException {
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■資産管理事業所情報取得処理 START");
    //    }
    //
    //    SelectClause selClause = new SelectClause();
    //    WhereClause where = new WhereClause();
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT_SEL);
    //    Map workRslt = null;
    //
    //    try {
    //        selClause.clear();
    //        where.clear();
    //        // 項目
    //        selClause.setDistinct(true);
    //
    //        selClause.column("A_SISNJGSH_NM");
    //
    //        // 検索条件
    //        where.longColumn("A_SISNJGSH_RID").equal(reqBo.getSisnjgshRid());
    //        // 処理実行
    //        Iterator it =
    //            SimpleSQLExecuter.select(conn, "E_SISNJGSH", selClause, where, hintClauseSel).iterator();
    //
    //        while (it.hasNext()) {
    //            // 検索結果レコードをMAPに格納
    //            workRslt = (HashMap)it.next();
    //            reqBo.setSisnjgshNm(workRslt.get("A_SISNJGSH_NM").toString());
    //        }
    //    } catch (SQLException e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("□□資産管理事業所情報取得処理異常");
    //        }
    //        // データベース異常
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("■■資産管理事業所情報取得処理 END");
    //    }
    //}
    ////CWK2-0018SP 追加終了
    //CWK2-0030PT2 削除終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 対応基本情報の更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @param lngTaiouId 対応基本ＩＤ
     * @throws BusinessComponentException ロジック例外
     */
    private void updateTaiou(DBConnection conn, EditInfoAlarmBO reqBo, long[] lngTaiouId)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■対応基本情報の更新処理START");
        }

        // 更新値
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        updClause.clear();
        where.clear();
        updClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.OFF);
        updClause.timestampColumn("A_HUKU_DT").setValue(reqBo.getTime());
        if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHODT_FU_SBT").setValue(reqBo.getKeihodtSbt());
        }
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getUserId());
        // 検索条件
        where.longColumn("A_TAIOU_ID").in(lngTaiouId);
        where.timestampColumn("A_HUKU_DT").isNull();

        try {
            // 処理実行
            SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);
        } catch (SQLException e) {
            // データベース異常
            if (MHH.isDebug()) {
                MHH.debug("□対応基本情報の更新異常");
            }
            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // 排他エラー
                reqBo.setErrorNaiyoLock(true);
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■対応基本情報の更新処理END");
        }
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 削除開始
    ///**
    // * <p>[概 要] 情報区分を設定を行います。</p>
    // * <p>[詳 細] 設定された監視装置ＩＤより資産管理会社の検索を行う。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0018SP対応により削除。</p>
    // * @param conn DBコネクション
    // * @param reqBo リクエストＢＯ
    // * @throws BusinessComponentException コンポーネント実行例外
    // */
    //private int getJohoKbn(DBConnection conn, SComSupportBasicEntryBO reqBo)
    //        throws BusinessComponentException {
    //
    //    int iJohoKbn = JohoKbnCdConstants.BL_MONITOR_ON;
    //    int iGyoukakuFlg = NullValueConstants.INT_NULL;
    //    ArrayList lst = null;
    //
    //    try {
    //        SComSisnKaiDAO dao = new SComSisnKaiDAO();
    //        lst = (ArrayList)dao.select(conn, reqBo);
    //
    //        if (lst != null && lst.size() > 0) {
    //            iGyoukakuFlg = Integer.parseInt((String)lst.get(0));
    //            if (iGyoukakuFlg == GyoukakuFlgConstants.FLAG_ON) {
    //                // 業拡フラグがオンの場合は 業拡監視対象とする。
    //                iJohoKbn = JohoKbnCdConstants.EXBIZ_MONITOR_ON;
    //            } else if (iGyoukakuFlg == GyoukakuFlgConstants.FLAG_OFF) {
    //                // 業拡フラグがオフの場合は ＢＬ監視対象とする。
    //                iJohoKbn = JohoKbnCdConstants.BL_MONITOR_ON;
    //            }
    //        }
    //    } catch (SQLException e) {
    //        // 例外が発生した場合。
    //        if (MHH.isDebug()) {
    //            MHH.debug("□□情報区分取得処理異常");
    //        }
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
    //
    //    return iJohoKbn;
    //}
    //CWK2-0018SP 削除開始

    //CWK2-0018SP 削除開始
    ///**
    // * <p>[概 要] 最新和名情報取得処理。</p>
    // * <p>[詳 細] 最新の和名、履歴IDの取得を行い 更新情報に設定する。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0018SP対応により削除。</p>
    // * @param conn DBコネクション
    // * @param reqBo 対応基本ビジネスオブジェクト
    // * @throws BusinessComponentException コンポーネント実行例外
    // * @throws EscapeBusinessComponentException コンポーネント実行例外
    // */
    //private void getMasterName(DBConnection conn, SComSupportBasicEntryBO reqBo)
    //        throws BusinessComponentException, EscapeBusinessComponentException {
    //
    //    // 名称取得用DAO
    //    SComItemNameSetDAO nameDao;
    //    // IDに紐づく名称を取得します。
    //    nameDao = new SComItemNameSetDAO();
    //    SComSupportBasicEntryBO nmBo = null;
    //
    //    try {
    //        nmBo = (SComSupportBasicEntryBO)((ArrayList)nameDao.select(conn, reqBo)).get(0);
    //        // パラメータ未設定項目について、ＤＢから取得した値で設定します。
    //
    //        // エリア区分履歴ID
    //        if (reqBo.getSitenCd() != NullValueConstants.INT_NULL) {
    //            if (reqBo.getSitenCd() != DB_INT_NULL) {
    //                if (nmBo.getSitenRid() != NullValueConstants.LONG_NULL) {
    //                    reqBo.setSitenRid(nmBo.getSitenRid());
    //                } else {
    //                    reqBo.setSitenRid(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setSitenRid(DB_INT_NULL);
    //            }
    //        } else {
    //            reqBo.setSitenRid(NullValueConstants.LONG_NULL);
    //        }
    //        // 県域履歴ID
    //        if (reqBo.getEigyoCd() != NullValueConstants.INT_NULL) {
    //            if (reqBo.getEigyoCd() != DB_INT_NULL) {
    //                if (nmBo.getEigyoRid() != NullValueConstants.LONG_NULL) {
    //                    reqBo.setEigyoRid(nmBo.getEigyoRid());
    //                } else {
    //                    reqBo.setEigyoRid(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setEigyoRid(DB_INT_NULL);
    //            }
    //        } else {
    //            reqBo.setEigyoRid(NullValueConstants.LONG_NULL);
    //        }
    //        // サービスセンタ履歴ID
    //        if (reqBo.getScCd() != NullValueConstants.INT_NULL) {
    //            if (reqBo.getScCd() != DB_INT_NULL) {
    //                if (nmBo.getScRid() != NullValueConstants.LONG_NULL) {
    //                    reqBo.setScRid(nmBo.getScRid());
    //                } else {
    //                    reqBo.setScRid(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setScRid(DB_INT_NULL);
    //            }
    //        } else {
    //            reqBo.setScRid(NullValueConstants.LONG_NULL);
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
    //            // ビル情報の検索は 業拡対象外 以外の場合
    //            // ビル履歴ID、ビル名称、資産管理会社履歴ID（ビル）
    //            if (reqBo.getBillId() != null) {
    //                if (reqBo.getBillId().length() != 0) {
    //                    if (nmBo.getBillNm() != null) {
    //                        reqBo.setBillNm(nmBo.getBillNm());
    //                    } else {
    //                        reqBo.setBillNm(DB_STRING_NULL);
    //                    }
    //                    if (nmBo.getBillRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setBillRid(nmBo.getBillRid());
    //                    } else {
    //                        reqBo.setBillRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setSisnkaiBkRid(nmBo.getSisnkaiBkRid());
    //                    } else {
    //                        reqBo.setSisnkaiBkRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getTokuteiOnFlg() != NullValueConstants.INT_NULL) {
    //                        reqBo.setTokuteiOnFlg(nmBo.getTokuteiOnFlg());
    //                    } else {
    //                        reqBo.setTokuteiOnFlg(DB_INT_NULL);
    //                    }
    //                } else {
    //                    reqBo.setBillNm(DB_STRING_NULL);
    //                    reqBo.setBillRid(DB_INT_NULL);
    //                    reqBo.setSisnkaiBkRid(DB_INT_NULL);
    //                    reqBo.setTokuteiOnFlg(DB_INT_NULL);
    //                }
    //            } else {
    //                if (reqBo.getBillNm() != null) {
    //                    reqBo.setBillId(DB_STRING_NULL);
    //                    reqBo.setBillRid(DB_INT_NULL);
    //                    reqBo.setSisnkaiBkRid(DB_INT_NULL);
    //                    reqBo.setTokuteiOnFlg(DB_INT_NULL);
    //                } else {
    //                    reqBo.setBillRid(NullValueConstants.LONG_NULL);
    //                    reqBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
    //                    reqBo.setTokuteiOnFlg(NullValueConstants.INT_NULL);
    //                }
    //            }
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF
    //                && reqBo.getJohokbnCd() != JohoKbnCdConstants.BL_MONITOR_OFF) {
    //            // 監視設備情報の検索は 業拡対象外 以外の場合
    //            // 監視装置履歴ID、対応装置名称、監視装置名称、号器、フロアCD、フロア名称
    //            if (reqBo.getSotiId() != null) {
    //                // 監視装置履歴ＩＤ
    //                if (reqBo.getSotiId().length() != 0) {
    //                    if (nmBo.getKsouchiRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setKsouchiRid(nmBo.getKsouchiRid());
    //                    } else {
    //                        reqBo.setKsouchiRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getTaiouSotNm() != null) {
    //                        reqBo.setTaiouSotNm(nmBo.getTaiouSotNm());
    //                    } else {
    //                        reqBo.setTaiouSotNm(DB_STRING_NULL);
    //                    }
    //                    if (nmBo.getSotNm2() != null) {
    //                        reqBo.setSotNm2(nmBo.getSotNm2());
    //                    } else {
    //                        reqBo.setSotNm2(DB_STRING_NULL);
    //                    }
    //                    if (nmBo.getGoki() != NullValueConstants.INT_NULL) {
    //                        reqBo.setGoki(nmBo.getGoki());
    //                    } else {
    //                        reqBo.setGoki(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getTaiouSotiSbtCd() != NullValueConstants.INT_NULL) {
    //                        reqBo.setTaiouSotiSbtCd(nmBo.getTaiouSotiSbtCd());
    //                    } else {
    //                        reqBo.setTaiouSotiSbtCd(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getUnitSu() != NullValueConstants.INT_NULL) {
    //                        reqBo.setUnitSu(nmBo.getUnitSu());
    //                    } else {
    //                        reqBo.setUnitSu(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnjghbCd() != NullValueConstants.INT_NULL) {
    //                        reqBo.setSisnjghbCd(nmBo.getSisnjghbCd());
    //                    } else {
    //                        reqBo.setSisnjghbCd(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnjgbuCd() != NullValueConstants.INT_NULL) {
    //                        reqBo.setSisnjgbuCd(nmBo.getSisnjgbuCd());
    //                    } else {
    //                        reqBo.setSisnjgbuCd(DB_INT_NULL);
    //                    }
    //                } else {
    //                    reqBo.setKsouchiRid(DB_INT_NULL);
    //                    reqBo.setTaiouSotiSbtCd(DB_INT_NULL);
    //                    reqBo.setUnitSu(DB_INT_NULL);
    //                    reqBo.setSisnjghbCd(DB_INT_NULL);
    //                    reqBo.setSisnjgbuCd(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setKsouchiRid(NullValueConstants.LONG_NULL);
    //                reqBo.setGoki(NullValueConstants.INT_NULL);
    //                reqBo.setTaiouSotiSbtCd(NullValueConstants.INT_NULL);
    //                reqBo.setUnitSu(NullValueConstants.INT_NULL);
    //                reqBo.setSisnjghbCd(NullValueConstants.INT_NULL);
    //                reqBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
    //            }
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF
    //                && reqBo.getJohokbnCd() != JohoKbnCdConstants.BL_MONITOR_OFF) {
    //            // フロア情報の検索は 業拡対象外 以外の場合
    //            // フロアCD
    //            if (reqBo.getFloorCd() != NullValueConstants.INT_NULL) {
    //                if (reqBo.getFloorCd() != DB_INT_NULL) {
    //                    if (nmBo.getFloorNm() != null) {
    //                        reqBo.setFloorNm(nmBo.getFloorNm());
    //                    } else {
    //                        reqBo.setFloorNm(DB_STRING_NULL);
    //                    }
    //                } else {
    //                    reqBo.setFloorNm(DB_STRING_NULL);
    //                }
    //            } else {
    //                reqBo.setFloorNm(DB_STRING_NULL);
    //            }
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
    //            // 資産管理会社情報の検索は 業拡対象外 以外の場合
    //            // 資産管理会社履歴ID、資産管理会社名称
    //            if (reqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
    //                if (reqBo.getSisnkaiSoCd() != DB_INT_NULL) {
    //                    if (nmBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setSisnkaiSoRid(nmBo.getSisnkaiSoRid());
    //                    } else {
    //                        reqBo.setSisnkaiSoRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnkaiTaNm() != null) {
    //                        reqBo.setSisnkaiTaNm(nmBo.getSisnkaiTaNm());
    //                    } else {
    //                        reqBo.setSisnkaiTaNm(DB_STRING_NULL);
    //                    }
    //                } else {
    //                    reqBo.setSisnkaiSoRid(DB_INT_NULL);
    //                    reqBo.setSisnkaiTaNm(DB_STRING_NULL);
    //                }
    //            } else {
    //                if (reqBo.getSisnkaiTaNm() != null) {
    //                    reqBo.setSisnkaiSoCd(DB_INT_NULL);
    //                    reqBo.setSisnkaiSoRid(DB_INT_NULL);
    //                } else {
    //                    reqBo.setSisnkaiSoRid(NullValueConstants.LONG_NULL);
    //                }
    //            }
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
    //            // 資産管理事業所情報の検索は 業拡対象外 以外の場合
    //            // 資産管理事業所履歴ID、資産管理事業所名称
    //            if (reqBo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
    //                if (reqBo.getSisnjgshCd() != DB_INT_NULL) {
    //                    if (nmBo.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setSisnjgshRid(nmBo.getSisnjgshRid());
    //                    } else {
    //                        reqBo.setSisnjgshRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnjgshNm() != null) {
    //                        reqBo.setSisnjgshNm(nmBo.getSisnjgshNm());
    //                    } else {
    //                        reqBo.setSisnjgshNm(DB_STRING_NULL);
    //                    }
    //                } else {
    //                    reqBo.setSisnjgshRid(DB_INT_NULL);
    //                    reqBo.setSisnjgshNm(DB_STRING_NULL);
    //                }
    //            } else {
    //                if (reqBo.getSisnjgshNm() != null) {
    //                    reqBo.setSisnjgshCd(DB_INT_NULL);
    //                    reqBo.setSisnjgshRid(DB_INT_NULL);
    //                } else {
    //                    reqBo.setSisnjgshRid(NullValueConstants.LONG_NULL);
    //                }
    //            }
    //        }
    //        // 警報内容名称の再設定は自動発行時は行わない。
    //
    //        if (MHH.isDebug()) {
    //            MHH.debug("##名称取得処理【正常終了】");
    //        }
    //    } catch (SQLException e) {
    //        // SQL例外
    //        if (MHH.isDebug()) {
    //            MHH.debug("##名称取得処理【失敗】");
    //        }
    //    } catch (Exception e) {
    //        // 例外
    //        if (MHH.isDebug()) {
    //            MHH.debug("##名称取得処理【失敗】");
    //        }
    //    }
    //}
    //CWK2-0018SP 削除終了

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SComSupportBasicEntryAutoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
