package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ピンポイント端末設定チェックDAOクラスです。</p>
 * <p>[詳 細] ピンポイント端末設定画面の選択されたピンポイント端末の端末状態を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class SelectSetUpPpntTermCheckDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetUpPpntTermCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_PPNT_TERM_CHECK_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetUpPpntTermCheckDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetUpPpntTermCheckDAO.class);

    /**
     * ビル検索から設定したレコードのリストです。
     */
    private List billDataList = null;

    /**
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetUpPpntTermCheckDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        SetupPpntTermBO param = (SetupPpntTermBO)bo;
        StringBuffer sb = new StringBuffer();

        //テーブル情報を取得
        List detailList = param.getRepeatBillSearchInfo();

        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        //取得項目
        sb.append("   RTRIM(EPP.A_BILL_ID) AS A_BILL_ID ");
        //結合エンティティ
        sb.append(" FROM  ");
        sb.append("  E_PIN_PNT EPP");
        //抽出条件
        sb.append(" WHERE ");

        for (int dataCnt = 0; dataCnt < detailList.size(); dataCnt++) {
            //最後の文字列の場合は、ORを入れない
            if (dataCnt == detailList.size() - 1) {
                sb.append("   TRIM(EPP.A_BILL_ID) = ?");
            } else {
                sb.append("   TRIM(EPP.A_BILL_ID) = ? OR ");
            }
        }

        sb.append(" GROUP BY  ");
        sb.append("   EPP.A_BILL_ID ");
        sb.append(" ORDER BY  ");
        sb.append("   EPP.A_BILL_ID ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List result   = new ArrayList();
        List resultDB = new ArrayList();
        // 重複データが存在するのを確認するためのフラグ
        boolean dataChkFlg = false;
        //取得したデータをListに詰める
        while (rs.next() && !dataChkFlg) {
            String billId = rs.getString("A_BILL_ID");
            resultDB.add(billId);
        }
        SetupPpntTermBO bo = new SetupPpntTermBO();
        if (resultDB.size() != 0) {
            // ビル検索画面から選択したデータの件数分以下の処理を繰り返す
            for (int dataCnt = 0; (dataCnt < billDataList.size()) && !dataChkFlg; dataCnt++) {
                SetupPpntTermBO detailBo = (SetupPpntTermBO)billDataList.get(dataCnt);
                // DBから取得したデータの件数分以下の処理を繰り返す
                for (int dbDataCnt = 0; dbDataCnt < resultDB.size(); dbDataCnt++) {
                    String billId = (String)resultDB.get(dbDataCnt);
                    // ビル検索画面から選択したデータがDBから取得したデータに存在する場合
                    if (detailBo.getBillId().equals(billId)) {
                        bo.setRepeatBillName(detailBo.getBillName());
                        dataChkFlg = true;
                    }
                }
                result.add(bo);
            }
        }

        return result;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
    throws SQLException {

        int index = 1;
        SetupPpntTermBO param = (SetupPpntTermBO)ibo;

        //テーブル情報を取得
        billDataList = param.getRepeatBillSearchInfo();

        //IN句の設定
        for (int dataCnt = 0; dataCnt < billDataList.size(); dataCnt++) {
            SetupPpntTermBO detailBo = (SetupPpntTermBO)billDataList.get(dataCnt);
            //埋め込み文字設定
            ps.setString(index++, detailBo.getBillId());
        }

        return ps;
    }
}

/*
 * $Log: SelectSetUpPpntTermCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
