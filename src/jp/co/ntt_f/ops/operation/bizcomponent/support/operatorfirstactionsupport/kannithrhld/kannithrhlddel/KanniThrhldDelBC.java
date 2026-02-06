package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhlddel;

import java.sql.SQLException;
import java.text.DecimalFormat;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.KanniThrhldDelReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispEndReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.operatorfirstactionsupport.AbstractOperatorFirstActionBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値通知削除のビジネスコンポーネントです。</p>
 * <p>[詳 細] 簡易しきい値削除要求電文の簡易しきい値管理IDに対応するレコードを簡易しきい値Enから削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/21 米谷 幸城 初版
 */
final class KanniThrhldDelBC extends AbstractOperatorFirstActionBC {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値通知削除処理";

    /**
     * 定間隔計測管理 終了要求パラメータの端末管理ＩＤ設定値です。
     */
    private static final String TERM_ID = "300.300.300.300";

    /**
     * 定間隔計測管理 終了要求パラメータの画面ＩＤ上7桁設定値です。
     */
    private static final String GAMEN_ID_HEAD = "M020200";

    /**
     * 定間隔計測管理 終了要求パラメータのユーザ区分ＣＤ設定値(11:監視端末)です。
     */
    private static final int USER_KBN_CD = 11;

    /**
     * 定間隔計測管理 終了要求パラメータの保守WEB識別フラグ設定値(0:設備監視)です。
     */
    private static final int HWEBFLG = 0;

    /**
     * 簡易しきい値管理ＩＤの0パディングフォーマット(16桁)です。
     */
    private static final String KANNI_SHIKII_ID_PADDING_FORMAT = "0000000000000000";

    /**
     * 簡易しきい値管理ＩＤの0パディングフォーマットからの下6桁切出し位置です。
     */
    private static final int KANNI_SHIKII_ID_SPLIT_INDEX = 6;

    /**
     * SimpleSQLExecuterで実行するDELETE SQLのヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment("KanniThrhldDelBC");

    /**
     * SimpleSQLExecuterで実行するDELETE SQLのヒント句に設定するアクセスパスです。
     */
    private static final String ACCESSPATH_KANNI_THRHLD = "INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)";

    /**
     * 簡易しきい値Enテーブル名です。
     */
    private static final String KANNI_THRHLD_TABLE_NAME = "E_KANNI_THRHLD";

    /**
     * 予期しないエラーのメッセージID(クライアント送信用)
     */
    private static final String SYSTEM_ERROR_MSG_ID = "CZ00102";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldDelBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldDelBC(BusinessComponentContext context) {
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
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }

        // 引継ぎパラメータを取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);
        KanniThrhldDelReqBO reqMsg = (KanniThrhldDelReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("　<コンテキストからの引継ぎパラメータ>");
            MHH.debug("　東西OPC識別：" + opcSbtCd);
            MHH.debug("  簡易しきい値削除要求電文=" + reqMsg);
        }

        // 簡易しきい値管理IDの下6桁文字列を取得する。
        DecimalFormat format = new DecimalFormat(KANNI_SHIKII_ID_PADDING_FORMAT);
        String kanniShikkiIdWk = format.format(reqMsg.getKanniShikiiId());
        String kanniShikkiIdSp
            = kanniShikkiIdWk.substring(kanniShikkiIdWk.length() - KANNI_SHIKII_ID_SPLIT_INDEX);

        // 定間隔計測終了要求処理の入力パラメータを設定する。
        RegIntMeasDispEndReqMsgBO endReqBO = new RegIntMeasDispEndReqMsgBO(reqMsg);
        // 個人氏名（漢字）
        endReqBO.setPersonalUserName(null);
        // 会社
        endReqBO.setCompanyNm(null);
        // 部署
        endReqBO.setBusyoNm(null);
        // 端末管理ID
        endReqBO.setTermId(TERM_ID);
        // ユーザ区分コード
        endReqBO.setUserKbnCd(USER_KBN_CD);
        // 処理結果
        endReqBO.setProcessResult(null);
        // メッセージID
        endReqBO.setDialogMessageId(null);
        // メッセージ
        endReqBO.setDialogMessage(null);
        // セッションID
        endReqBO.setSessionId(null);
        // 画面ID
        endReqBO.setGamenId(GAMEN_ID_HEAD + kanniShikkiIdSp);
        // 保守WEB識別フラグ
        endReqBO.setHwebFlg(HWEBFLG);

        // 入力パラメータをコンテキストに設定し、定間隔計測終了要求処理を実行する。
        context.put(RegIntMeasDispEndReqMsgBO.PARAM_KEY, endReqBO);
        IBusinessComponent regIntMeasEndReqBC = new RegIntMeasEndReqBC(context);
        regIntMeasEndReqBC.action();

        // 簡易しきい値削除処理
        // ヒント句の設定
        HintClause hint = new HintClause();
        hint.clear();
        hint.setAccessPath(ACCESSPATH_KANNI_THRHLD);
        hint.setComment(HINT_DEL);

        // WHERE条件の設定
        WhereClause where = new WhereClause();
        where.clear();
        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値削除要求電文の簡易しきい値管理ＩＤ）
        where.longColumn("A_KANNI_SHIKII_ID").equal(reqMsg.getKanniShikiiId());

        // DELETE文の発行(削除件数は無視する:0件削除でも正常扱い)
        try {
            SimpleSQLExecuter.delete(
                    conn, KANNI_THRHLD_TABLE_NAME, where, hint);
        } catch (SQLException ex) {
            throw new BusinessComponentException(ex.getMessage(), ex);
        }
    }
}

/*
 * $Log: KanniThrhldDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
