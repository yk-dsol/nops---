package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel;

import java.io.File;
import java.sql.SQLException;
import java.util.Calendar;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0046FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0046FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.FileUtils;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成テーブルＣＳＶ１ヶ月経過データ削除処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/09 CWK2-0046 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 * @author 2006/08/09 広瀬 直之 CWK2-0046FC2
 */
public class EDataSakuseiCsvDeleteBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EDataSakuseiCsvDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成テーブルＣＳＶ１ヶ月経過データ削除処理";

    /**
     * ＣＳＶファイルの削除に失敗した場合に出力するエラーログのメッセージ ID です。
     */
    private static final String CSV_DEL_ERROR = "LA00032";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EDataSakuseiCsvDeleteBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EDataSakuseiCsvDeleteBC(BusinessComponentContext context) {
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

        DBConnection conn = null;

        conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // BOの作成
        DataSakuseiBO dataSakuseiBO = new DataSakuseiBO();
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        if (req != null) {
            dataSakuseiBO.setUserId(req.getUserId());
        }
        // データ作成テーブルデータの削除
        dataSakuseiDelete(conn, dataSakuseiBO);
        // データ反映更新イベントテーブルデータの削除
        dataSaEventDelete(conn, dataSakuseiBO);
        // ＣＳＶファイルの削除
        csvDelete();

    }

    /**
     * <p>[概 要] データ作成テーブルデータの削除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param bo 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void dataSakuseiDelete(DBConnection conn, IBusinessObject bo) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("データ作成テーブル１ヶ月経過データ削除処理開始");
        }

        try {

            EDataSakuseiDeleteDAO dao = new EDataSakuseiDeleteDAO();
            dao.delete(conn, bo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("データ作成テーブル１ヶ月経過データ削除処理終了");
        }
    }

    /**
     * <p>[概 要] データ反映更新イベントテーブルデータの削除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param bo 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void dataSaEventDelete(DBConnection conn, IBusinessObject bo) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("データ反映更新イベントテーブル１ヶ月経過データ削除処理開始");
        }

        try {

            EDataSaEventDeleteDAO dao = new EDataSaEventDeleteDAO();
            dao.delete(conn, bo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("データ反映更新イベントテーブル１ヶ月経過データ削除処理終了");
        }
    }

    /**
     * <p>[概 要] ＣＳＶファイルの削除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void csvDelete() {

        if (MHH.isDebug()) {
            MHH.debug("１ヶ月経過ＣＳＶファイル削除処理開始");
        }

        File file = new File(AdhocConfigMap.get("DATA_SAKUSEI_CSVPATH"));

        File[] allFiles = file.listFiles();
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, -1);

        int count = 0;
        for (int i = 0; i < allFiles.length; i++) {

            if (allFiles[i].isFile() && cal.getTimeInMillis() >= allFiles[i].lastModified()) {
                try {

                    FileUtils.deleteRecursive(allFiles[i]);
                    count++;

                    if (MHH.isDebug()) {
                        MHH.debug("１ヶ月経過削除ＣＳＶファイル ＝＝＞ " + allFiles[i].getName());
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
            MHH.debug("１ヶ月経過ＣＳＶファイル削除処理終了");
            MHH.debug("１ヶ月経過ＣＳＶファイル削除件数 ＝＝＞ " + count);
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
 * $Log: EDataSakuseiCsvDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
