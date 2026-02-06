package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.io.File;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.FileUtils;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全国共通データ変更要求応答とＣＳＶファイルを削除するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class ComDataWkCsvDeleteBC extends AbstractOperationBusinessComponent {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataWkCsvDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ComDataWkCsvDeleteBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求応答とＣＳＶファイルを削除機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComDataWkCsvDeleteBC(BusinessComponentContext context) {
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

        ComDataCreateMdbMessageBO req = (ComDataCreateMdbMessageBO)
        context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // WKテーブルのデータを削除
            delWkTable(conn, req);

            // CSV ファイルを削除
            delCsvFile(context, req);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ＷＫ設備管理テーブルのデータ削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param req ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void delWkTable(DBConnection conn, ComDataCreateMdbMessageBO req)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // WKブロック支店履歴を削除します。
        WkTableDeleteDAO sitenDeleteDao = new WkTableDeleteDAO("TW_SITEN_HIS");
        sitenDeleteDao.delete(conn, req);

        // WK県域支店を削除します。
        WkTableDeleteDAO eigyoDeleteDao = new WkTableDeleteDAO("TW_EIGYO_HIS");
        eigyoDeleteDao.delete(conn, req);

        // WKサービスセンタを削除します。
        WkTableDeleteDAO scDeleteDao = new WkTableDeleteDAO("TW_SC_HIS");
        scDeleteDao.delete(conn, req);

        // WK資産管理会社を削除します。
        WkTableDeleteDAO sisnkaiDeleteDao = new WkTableDeleteDAO("TW_SISNKAI_HIS");
        sisnkaiDeleteDao.delete(conn, req);

        // WK資産管理事業本部を削除します。
        WkTableDeleteDAO sisnjghbDeleteDao = new WkTableDeleteDAO("TW_SISNJGHB_HIS");
        sisnjghbDeleteDao.delete(conn, req);

        // WK資産管理事業部を削除します。
        WkTableDeleteDAO sisnjgbuDeleteDao = new WkTableDeleteDAO("TW_SISNJGBU_HIS");
        sisnjgbuDeleteDao.delete(conn, req);

        // WK資産管理事業所を削除します。
        WkTableDeleteDAO sisnjgshDeleteDao = new WkTableDeleteDAO("TW_SISNJGSH_HIS");
        sisnjgshDeleteDao.delete(conn, req);

        // WK制御設備グループを削除します。
        WkTableDeleteDAO seigyogroupDeleteDao = new WkTableDeleteDAO("TW_SEIGYOGRP");
        seigyogroupDeleteDao.delete(conn, req);

        // WK制御項目を削除します。
        WkTableDeleteDAO seigyokomokuDeleteDao = new WkTableDeleteDAO("TW_SEIGYOKOMOKU");
        seigyokomokuDeleteDao.delete(conn, req);

        // WK試験設備グループを削除します。
        WkTableDeleteDAO sikengroupDeleteDao = new WkTableDeleteDAO("TW_SIKENGRP");
        sikengroupDeleteDao.delete(conn, req);

        // WK試験項目を削除します。
        WkTableDeleteDAO sikenkomokuDeleteDao = new WkTableDeleteDAO("TW_SIKENKOMOKU");
        sikenkomokuDeleteDao.delete(conn, req);

        // WK診断設備グループを削除します。
        WkTableDeleteDAO sindangroupDeleteDao = new WkTableDeleteDAO("TW_SINDANGRP");
        sindangroupDeleteDao.delete(conn, req);

        // WK診断計測を削除します。
        WkTableDeleteDAO sindanKeisokuDeleteDao = new WkTableDeleteDAO("TW_SINDANKEISOKU");
        sindanKeisokuDeleteDao.delete(conn, req);

        // WK診断内容を削除します。
        WkTableDeleteDAO sindanNaiyoDeleteDao = new WkTableDeleteDAO("TW_SINDANNAIYO");
        sindanNaiyoDeleteDao.delete(conn, req);

        // WK供給先を削除します。
        WkTableDeleteDAO kyokyuDeleteDao = new WkTableDeleteDAO("TW_KYOKYU");
        kyokyuDeleteDao.delete(conn, req);

        // WK計測単位を削除します。
        WkTableDeleteDAO keisokuTaniDeleteDao = new WkTableDeleteDAO("TW_KEISOKUTANI");
        keisokuTaniDeleteDao.delete(conn, req);

        // WK計測内容を削除します。
        WkTableDeleteDAO keisokunaiyoDeleteDao = new WkTableDeleteDAO("TW_KEISOKUNAIYO");
        keisokunaiyoDeleteDao.delete(conn, req);

        // WK警報種別を削除します。
        WkTableDeleteDAO keihousbtDeleteDao = new WkTableDeleteDAO("TW_KEIHOSBT");
        keihousbtDeleteDao.delete(conn, req);

        // WK警報内容を削除します。
        WkTableDeleteDAO keihouNaiyoDeleteDao = new WkTableDeleteDAO("TW_KEIHONAIYO");
        keihouNaiyoDeleteDao.delete(conn, req);

        // WK設置フロアを削除します。
        WkTableDeleteDAO stfoorDeleteDao = new WkTableDeleteDAO("TW_FLOOR");
        stfoorDeleteDao.delete(conn, req);

        // WK装置区分を削除します。
        WkTableDeleteDAO sotikbnDeleteDao = new WkTableDeleteDAO("TW_SOTIKBN");
        sotikbnDeleteDao.delete(conn, req);

        // WK装置群を削除します。
        WkTableDeleteDAO sotignDeleteDao = new WkTableDeleteDAO("TW_SOTIGN");
        sotignDeleteDao.delete(conn, req);

        // WK装置種別群を削除します。
        WkTableDeleteDAO sotisbDeleteDao = new WkTableDeleteDAO("TW_SOTISBT");
        sotisbDeleteDao.delete(conn, req);

        // WK装置分類を削除します。
        WkTableDeleteDAO sotibunruiDeleteDao = new WkTableDeleteDAO("TW_SOTIBUNRUI");
        sotibunruiDeleteDao.delete(conn, req);

        // WK対応分類を削除します。
        WkTableDeleteDAO taiobunruiDeleteDao = new WkTableDeleteDAO("TW_TAIOBUNRUI");
        taiobunruiDeleteDao.delete(conn, req);

        // WK地気端子種別を削除します。
        WkTableDeleteDAO tikitansisbtDeleteDao = new WkTableDeleteDAO("TW_TIKITANSISBT");
        tikitansisbtDeleteDao.delete(conn, req);

        // WKバージョン管理を削除します。
        WkTableDeleteDAO comnVerDeleteDao = new WkTableDeleteDAO("TW_COMN_VER");
        comnVerDeleteDao.delete(conn, req);
    }


    /**
     * <p>[概 要] ＣＳＶファイルを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void delCsvFile(BusinessComponentContext context, ComDataCreateMdbMessageBO req)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String sitenhisCSVFileName = req.getSitenhisCSVFileName();          // ブロック支店履歴テーブルのＣＳＶファイルの名前
        String eigyohisCSVFileName = req.getEigyohisCSVFileName();          // 県域支店履歴テーブルのＣＳＶファイルの名前
        String schisCSVFileName = req.getSchisCSVFileName();                // サービスセンタ履歴テーブルのＣＳＶファイルの名前
        String sisnkaiCSVFileName = req.getSisnkaiCSVFileName();            // 資産管理会社履歴テーブルのＣＳＶファイルの名前
        String sisnjghbhisCSVFileName = req.getSisnjghbhisCSVFileName();    // 資産管理事業本部履歴テーブルのＣＳＶファイルの名前
        String sisnjgbuhisCSVFileName = req.getSisnjgbuhisCSVFileName();    // 資産管理事業部履歴テーブルのＣＳＶファイルの名前
        String sisnjgshhisCSVFileName = req.getSisnjgshhisCSVFileName();    // 資産管理事業所履歴テーブルのＣＳＶファイルの名前
        String seigyogrpCSVFileName = req.getSeigyogrpCSVFileName();        // 制御設備グループテーブルのＣＳＶファイルの名前
        String seigyokomokuCSVFileName = req.getSeigyokomokuCSVFileName();  // 制御項目テーブルのＣＳＶファイルの名前
        String sikengrpCSVFileName = req.getSikengrpCSVFileName();          // 試験設備グループテーブルのＣＳＶファイルの名前
        String sikenkomokuCSVFileName = req.getSikenkomokuCSVFileName();    // 試験項目テーブルのＣＳＶファイルの名前
        String sindangrpCSVFileName = req.getSindangrpCSVFileName();        // 診断設備グループテーブルのＣＳＶファイルの名前
        String sindankeisokuCSVFileName = req.getSindankeisokuCSVFileName(); // 診断計測テーブルのＣＳＶファイルの名前
        String sindannaiyoCSVFileName = req.getSindannaiyoCSVFileName();    // 診断内容テーブルのＣＳＶファイルの名前
        String kyokyuCSVFileName = req.getKyokyuCSVFileName();              // 供給先テーブルのＣＳＶファイルの名前
        String keisokutaniCSVFileName = req.getKeisokutaniCSVFileName();    // 計測単位テーブルのＣＳＶファイルの名前
        String keisokunaiyoCSVFileName = req.getKeisokunaiyoCSVFileName();  // 計測内容テーブルのＣＳＶファイルの名前
        String keihosbtCSVFileName = req.getKeihosbtCSVFileName();          // 警報種別テーブルのＣＳＶファイルの名前
        String keihonaiyoCSVFileName = req.getKeihonaiyoCSVFileName();      // 警報内容テーブルのＣＳＶファイルの名前
        String floorCSVFileName = req.getFloorCSVFileName();                // フロア名テーブルのＣＳＶファイルの名前
        String sotikbnCSVFileName = req.getSotikbnCSVFileName();            // 装置区分テーブルのＣＳＶファイルの名前
        String sotignCSVFileName = req.getSotignCSVFileName();              // 装置群名テーブルのＣＳＶファイルの名前
        String sotisbtCSVFileName = req.getSotisbtCSVFileName();            // 装置種別群名テーブルのＣＳＶファイルの名前
        String sotibunruiCSVFileName = req.getSotibunruiCSVFileName();      // 装置分類テーブルのＣＳＶファイルの名前
        String taiobunruiCSVFileName = req.getTaiobunruiCSVFileName();      // 対応分類テーブルのＣＳＶファイルの名前
        String tikitansisbtCSVFileName = req.getTikitansisbtCSVFileName();  // 地気端子種別テールのＣＳＶファイルの名前
        String comnverCSVFileName = req.getComnVerCSVFileName();            // 共通データバージョン情報テーブルのＣＳＶファイルの名前

        // ブロック支店履歴ＣＳＶファイルを削除します。
        if (sitenhisCSVFileName != null) {
            deleteCSV(context, sitenhisCSVFileName);
        }

        // 県域支店ＣＳＶファイルを削除します。
        if (eigyohisCSVFileName != null) {
            deleteCSV(context, eigyohisCSVFileName);
        }

        // サービスセンタＣＳＶファイルを削除します。
        if (schisCSVFileName != null) {
            deleteCSV(context, schisCSVFileName);
        }

        // 資産管理会社ＣＳＶファイルを削除します。
        if (sisnkaiCSVFileName != null) {
            deleteCSV(context, sisnkaiCSVFileName);
        }

        // 資産管理事業本部ＣＳＶファイルを削除します。
        if (sisnjghbhisCSVFileName != null) {
            deleteCSV(context, sisnjghbhisCSVFileName);
        }

        // 資産管理事業部ＣＳＶファイルを削除します。
        if (sisnjgbuhisCSVFileName != null) {
            deleteCSV(context, sisnjgbuhisCSVFileName);
        }

        // 資産管理事業所ＣＳＶファイルを削除します。
        if (sisnjgshhisCSVFileName != null) {
            deleteCSV(context, sisnjgshhisCSVFileName);
        }

        // 制御設備グループＣＳＶファイルを削除します。
        if (seigyogrpCSVFileName != null) {
            deleteCSV(context, seigyogrpCSVFileName);
        }

        // 制御項目ＣＳＶファイルを削除します。
        if (seigyokomokuCSVFileName != null) {
            deleteCSV(context, seigyokomokuCSVFileName);
        }

        // 試験設備グループＣＳＶファイルを削除します。
        if (sikengrpCSVFileName != null) {
            deleteCSV(context, sikengrpCSVFileName);
        }

        // 試験項目ＣＳＶファイルを削除します。
        if (sikenkomokuCSVFileName != null) {
            deleteCSV(context, sikenkomokuCSVFileName);
        }

        // 診断設備グループＣＳＶファイルを削除します。
        if (sindangrpCSVFileName != null) {
            deleteCSV(context, sindangrpCSVFileName);
        }

        // 診断計測ＣＳＶファイルを削除します。
        if (sindankeisokuCSVFileName != null) {
            deleteCSV(context, sindankeisokuCSVFileName);
        }

        // 診断内容ＣＳＶファイルを削除します。
        if (sindannaiyoCSVFileName != null) {
            deleteCSV(context, sindannaiyoCSVFileName);
        }

        // 供給先ＣＳＶファイルを削除します。
        if (kyokyuCSVFileName != null) {
            deleteCSV(context, kyokyuCSVFileName);
        }

        // 計測単位ＣＳＶファイルを削除します。
        if (keisokutaniCSVFileName != null) {
            deleteCSV(context, keisokutaniCSVFileName);
        }

        // 計測内容ＣＳＶファイルを削除します。
        if (keisokunaiyoCSVFileName != null) {
            deleteCSV(context, keisokunaiyoCSVFileName);
        }

        // 警報種別ＣＳＶファイルを削除します。
        if (keihosbtCSVFileName != null) {
            deleteCSV(context, keihosbtCSVFileName);
        }

        // 警報内容ＣＳＶファイルを削除します。
        if (keihonaiyoCSVFileName != null) {
            deleteCSV(context, keihonaiyoCSVFileName);
        }

        // 設置フロアＣＳＶファイルを削除します。
        if (floorCSVFileName != null) {
            deleteCSV(context, floorCSVFileName);
        }

        // 装置区分ＣＳＶファイルを削除します。
        if (sotikbnCSVFileName != null) {
            deleteCSV(context, sotikbnCSVFileName);
        }

        // 装置群を削除します。
        if (sotignCSVFileName != null) {
            deleteCSV(context, sotignCSVFileName);
        }

        // 装置種別群ＣＳＶファイルを削除します。
        if (sotisbtCSVFileName != null) {
            deleteCSV(context, sotisbtCSVFileName);
        }

        // 装置分類ＣＳＶファイルを削除します。
        if (sotibunruiCSVFileName != null) {
            deleteCSV(context, sotibunruiCSVFileName);
        }

        // 対応分類ＣＳＶファイルを削除します。
        if (taiobunruiCSVFileName != null) {
            deleteCSV(context, taiobunruiCSVFileName);
        }

        // 地気端子種別ＣＳＶファイルを削除します。
        if (tikitansisbtCSVFileName != null) {
            deleteCSV(context, tikitansisbtCSVFileName);
        }

        // バージョン管理ＣＳＶファイルを削除します。
        if (comnverCSVFileName != null) {
            deleteCSV(context, comnverCSVFileName);
        }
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

        if (MHH.isDebug()) {
            MHH.debug("****** Start ComDataMergeBC.deleteCSV ******");
        }

        try {

             FileUtils.deleteRecursive(new File(csvPath));

        } catch (Exception e) {
            writeWarningLog(context, e);
        }

        if (MHH.isDebug()) {
            MHH.debug("****** End ComDataMergeBC.deleteCSV ******");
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
}

/*
 * $Log: ComDataWkCsvDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
