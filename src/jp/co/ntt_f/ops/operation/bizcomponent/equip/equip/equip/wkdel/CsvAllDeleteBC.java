package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel;

import java.io.File;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
// CWK2-0046FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0046FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.FileUtils;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全ＣＳＶファイルの削除処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/09 CWK2-0046 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 * @author 2006/08/09 広瀬 直之 CWK2-0046FC2
 */
public class CsvAllDeleteBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CsvAllDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全ＣＳＶファイル削除処理";

    /**
     * ＣＳＶファイルの削除に失敗した場合に出力するエラーログのメッセージ ID です。
     */
    private static final String CSV_DEL_ERROR = "LA00032";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CsvAllDeleteBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CsvAllDeleteBC(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("全ＣＳＶファイル削除処理実行");
        }

        File file = new File(AdhocConfigMap.get("DATA_SAKUSEI_CSVPATH"));
        File[] allFiles = file.listFiles();

        for (int i = 0; i < allFiles.length; i++) {

            if (allFiles[i].isFile()) {
                try {

                    FileUtils.deleteRecursive(allFiles[i]);

                    if (MHH.isDebug()) {
                        MHH.debug("削除ＣＳＶファイル ＝＝＞ " + allFiles[i].getName());
                    }

                } catch (Exception e) {
                    // CWK2-0046FC2 修正開始
                    //ErrorLogHelper logHelper = new ErrorLogHelper();
                    WarningLogHelper logHelper = new WarningLogHelper();
                    // CWK2-0046FC2 修正終了
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId(CSV_DEL_ERROR);
                    logHelper.setMessageValues(new Object[]{allFiles[i].getName()});
                    logHelper.writeLog();
                }
            }

        }
        if (MHH.isDebug()) {
            MHH.debug("全ＣＳＶファイル削除処理終了");
            MHH.debug("ＣＳＶファイル削除件数 ＝＝＞ " + allFiles.length);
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
}

/*
 * $Log: CsvAllDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */