package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.ntt_f.ops.common.util.csv.CSVReader;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全国共通データ変更要求のデータをＷＫにロードするビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class ComDataImportBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataImportBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(ComDataImportBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求データＷＫロード機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComDataImportBC(BusinessComponentContext context) {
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

        ComDataCreateMdbMessageBO req = (ComDataCreateMdbMessageBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userID = req.getUserId();

        DBConnection conn = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String sitenhisCSVFileName = req.getSitenhisCSVFileName();           // ブロック支店履歴テーブルのＣＳＶファイルの名前
            String eigyohisCSVFileName = req.getEigyohisCSVFileName();           // 県域支店履歴テーブルのＣＳＶファイルの名前
            String schisCSVFileName = req.getSchisCSVFileName();                 // サービスセンタ履歴テーブルのＣＳＶファイルの名前
            String sisnkaiCSVFileName = req.getSisnkaiCSVFileName();             // 資産管理会社履歴テーブルのＣＳＶファイルの名前
            String sisnjghbhisCSVFileName = req.getSisnjghbhisCSVFileName();     // 資産管理事業本部履歴テーブルのＣＳＶファイルの名前
            String sisnjgbuhisCSVFileName = req.getSisnjgbuhisCSVFileName();     // 資産管理事業部履歴テーブルのＣＳＶファイルの名前
            String sisnjgshhisCSVFileName = req.getSisnjgshhisCSVFileName();     // 資産管理事業所履歴テーブルのＣＳＶファイルの名前
            String seigyogrpCSVFileName = req.getSeigyogrpCSVFileName();         // 制御設備グループテーブルのＣＳＶファイルの名前
            String seigyokomokuCSVFileName = req.getSeigyokomokuCSVFileName();   // 制御項目テーブルのＣＳＶファイルの名前
            String sikengrpCSVFileName = req.getSikengrpCSVFileName();           // 試験設備グループテーブルのＣＳＶファイルの名前
            String sikenkomokuCSVFileName = req.getSikenkomokuCSVFileName();     // 試験項目テーブルのＣＳＶファイルの名前
            String sindangrpCSVFileName = req.getSindangrpCSVFileName();         // 診断設備グループテーブルのＣＳＶファイルの名前
            String sindankeisokuCSVFileName = req.getSindankeisokuCSVFileName(); // 診断計測テーブルのＣＳＶファイルの名前
            String sindannaiyoCSVFileName = req.getSindannaiyoCSVFileName();     // 診断内容テーブルのＣＳＶファイルの名前
            String kyokyuCSVFileName = req.getKyokyuCSVFileName();               // 供給先テーブルのＣＳＶファイルの名前
            String keisokutaniCSVFileName = req.getKeisokutaniCSVFileName();     // 計測単位テーブルのＣＳＶファイルの名前
            String keisokunaiyoCSVFileName = req.getKeisokunaiyoCSVFileName();   // 計測内容テーブルのＣＳＶファイルの名前
            String keihosbtCSVFileName = req.getKeihosbtCSVFileName();           // 警報種別テーブルのＣＳＶファイルの名前
            String keihonaiyoCSVFileName = req.getKeihonaiyoCSVFileName();       // 警報内容テーブルのＣＳＶファイルの名前
            String floorCSVFileName = req.getFloorCSVFileName();                 // フロア名テーブルのＣＳＶファイルの名前
            String sotikbnCSVFileName = req.getSotikbnCSVFileName();             // 装置区分テーブルのＣＳＶファイルの名前
            String sotignCSVFileName = req.getSotignCSVFileName();               // 装置群名テーブルのＣＳＶファイルの名前
            String sotisbtCSVFileName = req.getSotisbtCSVFileName();             // 装置種別群名テーブルのＣＳＶファイルの名前
            String sotibunruiCSVFileName = req.getSotibunruiCSVFileName();       // 装置分類テーブルのＣＳＶファイルの名前
            String taiobunruiCSVFileName = req.getTaiobunruiCSVFileName();       // 対応分類テーブルのＣＳＶファイルの名前
            String tikitansisbtCSVFileName = req.getTikitansisbtCSVFileName();   // 地気端子種別テーブルのＣＳＶファイルの名前
            String comnverCSVFileName = req.getComnVerCSVFileName();             // 共通データバージョン情報テーブルのＣＳＶファイルの名前

            if (sitenhisCSVFileName != null) {
                insTwSitenHis(conn, sitenhisCSVFileName, userID);               // ブロック支店履歴テーブルにＣＳＶからのデータを追加します
            }
            if (eigyohisCSVFileName != null) {
                insTwEigyoHis(conn, eigyohisCSVFileName, userID);               // 県域支店履歴テーブルにＣＳＶからのデータを追加します
            }
            if (schisCSVFileName != null) {
                insTwScHis(conn, schisCSVFileName, userID);                     // サービスセンタ履歴テーブルにＣＳＶからのデータを追加します
            }
            if (sisnkaiCSVFileName != null) {
                insTwSisnkaiHis(conn, sisnkaiCSVFileName, userID);              // 資産管理会社履歴テーブルにＣＳＶからのデータを追加します
            }
            if (sisnjghbhisCSVFileName != null) {
                insTwSisnighbHis(conn, sisnjghbhisCSVFileName, userID);         // 資産管理事業本部履歴テーブルにＣＳＶからのデータを追加します
            }
            if (sisnjgbuhisCSVFileName != null) {
                insTwSisnjgbuHis(conn, sisnjgbuhisCSVFileName, userID);         // 資産管理事業部履歴テーブルにＣＳＶからのデータを追加します
            }
            if (sisnjgshhisCSVFileName != null) {
                insTwSisnjgshHis(conn, sisnjgshhisCSVFileName, userID);         // 資産管理事業所履歴テーブルにＣＳＶからのデータを追加します
            }
            if (seigyogrpCSVFileName != null) {
                insTwSeigyogrp(conn, seigyogrpCSVFileName, userID);             // 制御設備グループテーブルにＣＳＶからのデータを追加します
            }
            if (seigyokomokuCSVFileName != null) {
                insTwSeigyokomoku(conn, seigyokomokuCSVFileName, userID);       // 制御項目テーブルにＣＳＶからのデータを追加します
            }
            if (sikengrpCSVFileName != null) {
                insTwSikengrp(conn, sikengrpCSVFileName, userID);               // 試験設備グループテーブルにＣＳＶからのデータを追加します
            }
            if (sikenkomokuCSVFileName != null) {
                insTwSikenkomoku(conn, sikenkomokuCSVFileName, userID);         // 試験項目テーブルにＣＳＶからのデータを追加します
            }
            if (sindangrpCSVFileName != null) {
                insTwSindangrp(conn, sindangrpCSVFileName, userID);             // 診断設備グループテーブルにＣＳＶからのデータを追加します
            }
            if (sindankeisokuCSVFileName != null) {
                insTwSindankeisoku(conn, sindankeisokuCSVFileName, userID);     // 診断計測テーブルにＣＳＶからのデータを追加します
            }
            if (sindannaiyoCSVFileName != null) {
                insTwSindannaiyo(conn, sindannaiyoCSVFileName, userID);         // 診断内容テーブルにＣＳＶからのデータを追加します
            }
            if (kyokyuCSVFileName != null) {
                insTwKyokyu(conn, kyokyuCSVFileName, userID);                   // 供給先テーブルにＣＳＶからのデータを追加します
            }
            if (keisokutaniCSVFileName != null) {
                insTwKeisokutani(conn, keisokutaniCSVFileName, userID);         // 計測単位テーブルにＣＳＶからのデータを追加します
            }
            if (keisokunaiyoCSVFileName != null) {
                insTwKeisokunaiyo(conn, keisokunaiyoCSVFileName, userID);       // 計測内容テーブルにＣＳＶからのデータを追加します
            }
            if (keihosbtCSVFileName != null) {
                insTwKeihosbt(conn, keihosbtCSVFileName, userID);               // 警報種別テーブルにＣＳＶからのデータを追加します
            }
            if (keihonaiyoCSVFileName != null) {
                insTwKeihonaiyo(conn, keihonaiyoCSVFileName, userID);           // 警報内容テーブルにＣＳＶからのデータを追加します
            }
            if (floorCSVFileName != null) {
                insTwFloor(conn, floorCSVFileName, userID);                     // フロア名テーブルにＣＳＶからのデータを追加します
            }
            if (sotikbnCSVFileName != null) {
                insTwSotikbn(conn, sotikbnCSVFileName, userID);                 // 装置区分テーブルにＣＳＶからのデータを追加します
            }
            if (sotignCSVFileName != null) {
                insTwSotign(conn, sotignCSVFileName, userID);                   // 装置群名テーブルにＣＳＶからのデータを追加します
            }
            if (sotisbtCSVFileName != null) {
                insTwSotisbt(conn, sotisbtCSVFileName, userID);                 // 装置種別群名テーブルにＣＳＶからのデータを追加します
            }
            if (sotibunruiCSVFileName != null) {
                insTwSotibunrui(conn, sotibunruiCSVFileName, userID);           // 装置分類テーブルにＣＳＶからのデータを追加します
            }
            if (taiobunruiCSVFileName != null) {
                insTwTaiobunrui(conn, taiobunruiCSVFileName, userID);           // 対応分類テーブルにＣＳＶからのデータを追加します
            }
            if (tikitansisbtCSVFileName != null) {
                insTwTikitansisbt(conn, tikitansisbtCSVFileName, userID);       // 地気端子種別テーブルにＣＳＶからのデータを追加します
            }
            if (comnverCSVFileName != null) {
                insTwComnVer(conn, comnverCSVFileName, userID);                 // 共通データバージョン情報テーブルにＣＳＶからのデータを追加します
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
     * <p>[概 要] ブロック支店履歴テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSitenHis(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSitenHisInsertDAO sitenhisInsDao = new TwSitenHisInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        if (MHH.isDebug()) {
            MHH.debug(" ブロック支店履歴 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("ブロック支店履歴 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sitenhisInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : ブロック支店履歴登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : ブロック支店履歴登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("ブロック支店履歴 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 県域支店履歴テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwEigyoHis(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwEigyoHisInsertDAO eigyohisInsDao = new TwEigyoHisInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 県域支店履歴csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("県域支店履歴 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = eigyohisInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 県域支店履歴登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 県域支店履歴登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("県域支店履歴 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] サービスセンタ履歴テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwScHis(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwScHisInsertDAO schisInsDao = new TwScHisInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" サービスセンタ履歴csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("サービスセンタ履歴 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = schisInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : サービスセンタ履歴登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : サービスセンタ履歴登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("サービスセンタ履歴 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 資産管理会社履歴テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSisnkaiHis(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSisnkaiHisInsertDAO sisnkaihisInsDao = new TwSisnkaiHisInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 資産管理会社履歴 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("資産管理会社履歴 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sisnkaihisInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 資産管理会社履歴登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 資産管理会社履歴登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("資産管理会社履歴 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 資産管理事業本部履歴テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSisnighbHis(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSisnighbHisInsertDAO sisnighbhisInsDao = new TwSisnighbHisInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 資産管理事業本部履歴csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("資産管理事業本部履歴 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sisnighbhisInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 資産管理事業本部履歴登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 資産管理事業本部履歴登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("資産管理事業本部履歴 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 資産管理事業部履歴テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSisnjgbuHis(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSisnjgbuHisInsertDAO sisnjgbuhisInsDao = new TwSisnjgbuHisInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 資産管理事業部履歴csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("資産管理事業部履歴 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sisnjgbuhisInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 資産管理事業部履歴登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 資産管理事業部履歴登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("資産管理事業部履歴 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 資産管理事業所履歴テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSisnjgshHis(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSisnjgshHisInsertDAO sisnjgshhisInsDao = new TwSisnjgshHisInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 資産管理事業所履歴csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("資産管理事業所履歴 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sisnjgshhisInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 資産管理事業所履歴登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 資産管理事業所履歴登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("資産管理事業所履歴 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 制御設備グループテーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSeigyogrp(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSeigyogrpInsertDAO seigyogrpInsDao = new TwSeigyogrpInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("制御設備グループ csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("制御設備グループ ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = seigyogrpInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 制御設備グループ登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 制御設備グループ登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("制御設備グループ ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 制御項目テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSeigyokomoku(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSeigyokomokuInsertDAO seigyokomokuInsDao = new TwSeigyokomokuInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 制御項目テーブルcsvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("制御項目テーブル ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = seigyokomokuInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 制御項目テーブル登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 制御項目テーブル登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("制御項目テーブル ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 試験設備グループテーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSikengrp(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSikengrpInsertDAO sikengrpInsDao = new TwSikengrpInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 試験設備グループ csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("試験設備グループ ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sikengrpInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 試験設備グループ登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 試験設備グループ登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("試験設備グループ ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 試験項目テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSikenkomoku(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSikenkomokuInsertDAO sikenkomokuInsDao = new TwSikenkomokuInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 試験項目 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("試験項目 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sikenkomokuInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 試験項目登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 試験項目登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("試験項目 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 診断設備グループテーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSindangrp(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSindangrpInsertDAO sindangrpInsDao = new TwSindangrpInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("診断設備グループ ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
                reqMesBo.setCsvRowData(row);
                reqMesBo.setUserId(userID);
            int count = sindangrpInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 診断設備グループ登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 診断設備グループ登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("診断設備グループ ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 診断計測テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSindankeisoku(DBConnection conn, String csvFileName, String userID)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSindankeisokuInsertDAO sindankeisokuInsDao = new TwSindankeisokuInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("診断計測 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug(" 診断計測 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sindankeisokuInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 診断計測登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 診断計測登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("診断計測 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 診断内容テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSindannaiyo(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSindannaiyoInsertDAO sindannaiyoInsDao = new TwSindannaiyoInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 診断内容 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("診断内容 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sindannaiyoInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 診断内容登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 診断内容登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("診断内容 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 供給先テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKyokyu(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwKyokyuInsertDAO kyokyuInsDao = new TwKyokyuInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("供給先 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("供給先 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = kyokyuInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 供給先登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 供給先登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("供給先 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 計測単位テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKeisokutani(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwKeisokutaniInsertDAO keisokutaniInsDao = new TwKeisokutaniInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 計測単位 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("計測単位 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = keisokutaniInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 計測単位登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 計測単位登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("計測単位 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 計測内容テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKeisokunaiyo(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwKeisokunaiyoInsertDAO keisokunaiyoInsDao = new TwKeisokunaiyoInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 計測内容 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("計測内容 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = keisokunaiyoInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 計測内容登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 計測内容登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("計測内容 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 警報種別テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKeihosbt(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwKeihosbtInsertDAO keihosbtInsDao = new TwKeihosbtInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("警報種別 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("警報種別 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = keihosbtInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 警報種別登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 警報種別登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("警報種別 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 警報内容テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKeihonaiyo(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwKeihonaiyoInsertDAO keihonaiyoInsDao = new TwKeihonaiyoInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("警報内容 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("警報内容 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = keihonaiyoInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 警報内容登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 警報内容登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("警報内容 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] フロア名テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwFloor(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwFloorInsertDAO floorInsDao = new TwFloorInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("フロア名 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("フロア名 ＷＫ登録 START");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = floorInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : フロア名登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : フロア名登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("フロア名 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 装置区分テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotikbn(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSotikbnInsertDAO sotikbnInsDao = new TwSotikbnInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("装置区分 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("装置区分 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sotikbnInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 装置区分登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 装置区分登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("装置区分 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 装置群名テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotign(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSotignInsertDAO sotignInsDao = new TwSotignInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("装置群名 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("装置群名 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sotignInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 装置群名登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 装置群名登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("装置群名 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 装置種別群名テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotisbt(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSotisbtInsertDAO sotisbtInsDao = new TwSotisbtInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("装置種別群名 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("装置種別群名 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sotisbtInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 装置種別群名登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 装置種別群名登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("装置種別群名 ＷＫ登録 END");
        }
    }

    /**
     * <p>[概 要] 装置分類テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotibunrui(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwSotibunruiInsertDAO sotibunruiInsDao = new TwSotibunruiInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug(" 装置分類 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("装置分類 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = sotibunruiInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 装置分類登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 装置分類登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("装置分類 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 対応分類テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwTaiobunrui(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwTaiobunruiInsertDAO taiobunruiInsDao = new TwTaiobunruiInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("対応分類 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("対応分類 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = taiobunruiInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 対応分類登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 対応分類登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("対応分類 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] 地気端子種別テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwTikitansisbt(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        TwTikitansisbtInsertDAO tikitansisbtInsDao = new TwTikitansisbtInsertDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("地気端子種別 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("地気端子種別 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = tikitansisbtInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : 地気端子種別登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : 地気端子種別登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("地気端子種別 ＷＫ登録 END ");
        }
    }

    /**
     * <p>[概 要] バージョン管理テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwComnVer(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();

        VersionDataImportDAO comnverInsDao = new VersionDataImportDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        if (MHH.isDebug()) {
            MHH.debug("バージョン管理 csvListのsize<<>><<>> --->" + csvList.size());
        }

        if (MHH.isDebug()) {
            MHH.debug("バージョン管理 ＷＫ登録 START ");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);
            int count = comnverInsDao.insert(conn, reqMesBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("OK : バージョン管理登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ERR : バージョン管理登録(Interface)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("バージョン管理 ＷＫ登録 END ");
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
 * $Log: ComDataImportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
