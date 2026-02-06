package jp.co.ntt_f.ops.publishing.common.services.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipUnyoFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運用中の監視パターンＣＤを検索します。</p>
 * <p>[詳 細] SELECT ～ FOR UPDATE または、NOWAITでロックします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/09/25 CWK2-0169MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/09/25 瀧宮 善正 CWK2-0169MA 機能改善
 * @see AbstractSelectDAO
 */
public final class SelectUnyoKansipCdLockDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectUnyoKansipCdLockDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * FOR UPDATE を表す定数です。
     */
    public static final String FOR_UPDATE = " FOR UPDATE ";

    /**
     * FOR UPDATE NOWAIT を表す定数です。
     */
    public static final String FOR_UPDATE_NOWAIT = " FOR UPDATE NOWAIT ";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "運用中監視パターンＣＤ検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectUnyoKansipCdLockDAO.class);

    /**
     * ロック用文字列
     */
    private String forUpdate = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newForUpdate ロック用文字列
     */
    public SelectUnyoKansipCdLockDAO(String newForUpdate) {
        super(FUNCTION_NAME, null);
        forUpdate = newForUpdate;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectUnyoKansipCdLockDAO") + " ");
        sb.append("A_KANSIP_CD ");
        sb.append("FROM ");
        sb.append("E_KANSI_PTN ");
        sb.append("WHERE ");
        sb.append("A_KANSIP_UNYO_FLG = ? ");

        if (forUpdate != null) {
            sb.append(forUpdate);
        }
        //CWK2-0169MA 追加開始
        sb.append("ORDER BY ");
        sb.append("A_KANSIP_CD ");
        //CWK2-0169MA 追加終了
        return sb.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        ps.setInt(1, KansipUnyoFlgConstants.FLAG_ON);

        return ps;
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

        List list = new ArrayList();

        while (rs.next()) {
            list.add(rs.getString("A_KANSIP_CD"));
        }
        return list;
    }

}

/*
 * $Log: SelectUnyoKansipCdLockDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */