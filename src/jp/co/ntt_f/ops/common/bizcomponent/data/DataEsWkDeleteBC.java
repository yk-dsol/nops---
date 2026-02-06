package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 差分データ、ＷＫデータ削除機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
public final class DataEsWkDeleteBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataEsWkDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataEsWkDeleteBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分データ、ＷＫデータ削除処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataEsWkDeleteBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        AbstractBusinessComponent dataEsDeleteBC = null;
        AbstractBusinessComponent dataWkDeleteBC = null;

        DataSakuseiBO dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        if (DataSasbtCdConstants.BILL_EN == dbo.getDataSasbtCd()) {
            // ビルの差分データ、ＷＫデータ削除処理です。
            dataEsDeleteBC = new MonitorDataEsDeleteBilBC(context);
            dataWkDeleteBC = new MonitorDataWkDeleteBilBC(context);

            dataEsDeleteBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[ビルの差分データ削除実施]");
            }

            dataWkDeleteBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[ビルのＷＫデータ削除実施]");
            }

        } else if (DataSasbtCdConstants.RE_EN == dbo.getDataSasbtCd()) {
            // REの差分データ、ＷＫデータ削除処理です。
            dataWkDeleteBC = new MonitorDataWkDeleteReBC(context);
            dataEsDeleteBC = new MonitorDataEsDeleteReBC(context);

            dataEsDeleteBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[REの差分データ削除実施]");
            }

            dataWkDeleteBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[REのＷＫデータ削除実施]");
            }

        } else if (DataSasbtCdConstants.SNMP_EN == dbo.getDataSasbtCd()) {
            // SNMPの差分データ、ＷＫデータ削除処理です。
            dataWkDeleteBC = new MonitorDataWkDeleteSnmpBC(context);
            dataEsDeleteBC = new MonitorDataEsDeleteSnmpBC(context);

            dataEsDeleteBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[SNMPの差分データ削除実施]");
            }

            dataWkDeleteBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[SNMPのＷＫデータ削除実施]");
            }

        }

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
        }

    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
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
 * $Log: DataEsWkDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

