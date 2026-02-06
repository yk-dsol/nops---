package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ作成用の抽象データアクセスオブジェクトです。</p>
 * <p>[詳 細] 共有オブジェクト格納オブジェクトよりスキーマ名を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public abstract class AbstractSchemaDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSchemaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AbstractSchemaDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力する実行機能名です。
     */
    private String functionName;

    /**
     * ログに出力するユーザIDです。
     */
    private String userId;

    /**
     * WK・差分テーブルのスキーマ名です。
     */
    protected String wkSchemaNm;

    /**
     * 設備監視のスキーマ名です。
     */
    protected String kanshiSchemaNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public AbstractSchemaDAO(BusinessComponentContext context, String newFunctionName, String newUserId) {
        functionName = newFunctionName;
        userId = newUserId;
        AbstractSchemaBO bo = (AbstractSchemaBO)context.get(AbstractSchemaBO.PARAM_KEY);
        if (bo != null) {
            wkSchemaNm = bo.getWkSchemaNm();
            kanshiSchemaNm = bo.getKanshiSchemaNm();
        } else {
            if (MHH.isDebug()) {
                MHH.debug("■AbstractSchemaBO 未取得■functionName = " + newFunctionName);
            }
        }
    }

    /**
     * <p>[概 要] WK・差分テーブルのスキーマ名をテーブル名に付加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableNm テーブル名
     * @return スキーマ名を付加したテーブル名
     */
    protected String concatWkSchemaNm(String tableNm) {
        return wkSchemaNm + "." + tableNm;
    }

    /**
     * <p>[概 要] 設備監視のスキーマ名をテーブル名に付加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableNm テーブル名
     * @return スキーマ名を付加したテーブル名
     */
    protected String concatKanshiSchemaNm(String tableNm) {
        return kanshiSchemaNm + "." + tableNm;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    protected void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: AbstractSchemaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

