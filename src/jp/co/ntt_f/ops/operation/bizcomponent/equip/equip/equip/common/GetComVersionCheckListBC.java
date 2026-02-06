package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.csv.CSVReader;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.IVersionExportRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.VersionExportRmiRequestBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.VersionExportRmiResponseBO;
import jp.co.nttcom.parts.io.FileUtils;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全国共通データバージョン差異比較結果リスト取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/14 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/14 中村 哲也 初版
 */
public class GetComVersionCheckListBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetComVersionCheckListBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データバージョン差異比較結果リスト取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetComVersionCheckListBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetComVersionCheckListBC(BusinessComponentContext context) {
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
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        GetComVersionCheckListBO chkBO =
            (GetComVersionCheckListBO) context.get(GetComVersionCheckListBO.PARAM_KEY);

        List matchList = new ArrayList();
        List unMatchList = new ArrayList();
        Map versionData = new HashMap();

        DBConnection conn = null;

        try {

            // 設備管理データの抽出(Sophia(RMI)呼出) / Oracle7 ⇒ CSV（VersionExportRMI）
            IVersionExportRMI verObj =
                (IVersionExportRMI) getRemoteObject(IVersionExportRMI.VERSIONEXPORT_RMI);
            // 依頼電文(BO)
            VersionExportRmiRequestBO reqBo = new VersionExportRmiRequestBO();
            reqBo.setOpcSbtCd(chkBO.getOpcSbtCd());
            reqBo.setUserId(chkBO.getUserId());

            // 応答電文(BO)
            VersionExportRmiResponseBO resBo = null;

            resBo = (VersionExportRmiResponseBO)verObj.getData(reqBo);

            // 処理結果
            String processResult = resBo.getProcessResult();
            if (processResult.equals((ProcessResultConstants.ERROR))) {
                writeFatalLog(context);
                throw new EscapeBusinessComponentException();
            } else {
                // CSVファイル名をセット
                chkBO.setComnVerCSVFileName(resBo.getComnVerCSVFileName());
            }

            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            ComVersionGetDAO dao = new ComVersionGetDAO(reqBo.getUserId());

            // DB(設備監視側) バージョン管理
            ArrayList dbRows = (ArrayList) dao.select(conn, null);

            // CSV(設備管理側) 共通データバージョン情報
            ArrayList csvRows = null;
            if (chkBO.getComnVerCSVFileName() != null) {
                csvRows = getComnVer(conn, chkBO.getComnVerCSVFileName());
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("(設備管理側) 共通データバージョン情報CSVファイル名無し");
                }

            }
            if (csvRows == null) {
                csvRows = new ArrayList();
            }

            // 監視及び管理のレコード数の差は無視
            for (int i = 0; i < dbRows.size(); i++) {
                ComVersionBO dbRow = (ComVersionBO) dbRows.get(i);

                String setubiTblNm = dbRow.getSetubiTblNm();
                int versionNo = dbRow.getVersionNo();

                for (int k = 0; k < csvRows.size(); k++) {
                    ComVersionBO csvRow = (ComVersionBO) csvRows.get(k);
                    if (csvRow.getSetubiTblNm().equals(setubiTblNm)) {
                        versionData.put(GetComVersionCheckListBO.SETUBI_TABLE_NAME, setubiTblNm);
                        versionData.put(GetComVersionCheckListBO.VERSION_NO, Integer.toString(versionNo));

                        if (csvRow.getVersionNo() != versionNo) {
                            // 不一致
                            unMatchList.add(versionData);
                        } else {
                            // 一致
                            matchList.add(versionData);
                        }
                    }
                }
            }

            // 全国共通データバージョン差異比較結果リスト格納BOに結果を格納する
            chkBO.setMatchList(matchList);
            chkBO.setUnMatchList(unMatchList);

            if (MHH.isDebug()) {
                MHH.debug("全国共通データバージョン一致数  :" + matchList.size());
                MHH.debug("全国共通データバージョン不一致数:" + unMatchList.size());
            }

            context.put(GetComVersionCheckListBO.PARAM_KEY, chkBO);

        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } finally {
            // WKデータ・CSVファイル削除
            if (MHH.isDebug()) {
                MHH.debug("◇ファイル削除◇共通データバージョン情報 CSV名 = " + chkBO.getComnVerCSVFileName());
            }
            deleteCSV(context, chkBO.getComnVerCSVFileName());

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        }
    }

    /**
    * <p>[概 要] ＣＳＶより ComVersionBO オブジェクトに格納します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn データコネクション
    * @param csvFileName ＣＳＶファイルの名前
    * @return ComVersionBO オブジェクトの集合
    * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    */
    public ArrayList getComnVer(DBConnection conn, String csvFileName)
            throws BusinessComponentException, EscapeBusinessComponentException {
        ArrayList csvList = readCsvDocument(csvFileName);

        ArrayList csvRows = new ArrayList();
        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            ComVersionBO csvRow = new ComVersionBO();
            csvRow.setSetubiTblNm(temp[0]); // テーブル名
            csvRow.setVersionNo(Integer.parseInt(temp[2])); // バージョン番号

            csvRows.add(csvRow);
        }
        return csvRows;
    }

    /**
     * <p>[概 要] ＣＳＶファイルを読みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csvFileName ＣＳＶファイルの名前
     * @return ＣＳＶファイルのデータ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public ArrayList readCsvDocument(String csvFileName)
            throws BusinessComponentException, EscapeBusinessComponentException {

        ArrayList list = new ArrayList();

        CSVReader reader = null;
        try {

            reader = new CSVReader(csvFileName);
            String[] row;

            do {
                row = reader.readLine();
                if (row != null) {
                    list.add(row);
                }
            } while (row != null);

        } catch (FileNotFoundException ef) {
            if (MHH.isDebug()) {
                MHH.debug(ef.getMessage());
            }
            throw new EscapeBusinessComponentException();
        } catch (IOException e) {
            if (MHH.isDebug()) {
                MHH.debug(e.getMessage());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                if (MHH.isDebug()) {
                    MHH.debug(e.getMessage());
                }
            }
        }

        return list;
    }

    /**
     * <p>[概 要] ＣＳＶファイルを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param csvPath ＣＳＶファイルのPATH
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    public void deleteCSV(BusinessComponentContext context, String csvPath)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

             FileUtils.deleteRecursive(new File(csvPath));

        } catch (Exception e) {
            writeWarningLog(context, e);
        }

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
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
 * $Log: GetComVersionCheckListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
