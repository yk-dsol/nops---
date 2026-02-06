package jp.co.ntt_f.ops.operation.common.bizcomponent.soap;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;

/**
 * <p>[概 要] SOAPパラメータチェック処理を実行するクラスの抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public abstract class AbstractSoapCheckBusinessComponent extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSoapCheckBusinessComponent.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * パラメータの設定誤りのメッセージIDです。
     */
    private static final String MSG_PARAM_ERROR = "LZ00111";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractSoapCheckBusinessComponent() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractSoapCheckBusinessComponent(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] パラメータ設定誤りを表すエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgValue メッセージのプレースホルダに埋め込む値
     */
    protected final void writeErrorLogParam(String functionName, String userId, String[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(MSG_PARAM_ERROR);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: AbstractSoapCheckBusinessComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
