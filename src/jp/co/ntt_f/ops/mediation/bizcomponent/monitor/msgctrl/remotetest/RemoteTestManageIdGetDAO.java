package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔試験管理ID取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/26 CWK2-0248 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/6/26 野崎 啓史 CWK2-0248 PT2 故障対応
 */
public class RemoteTestManageIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "RemoteTestManageIdGetDAO");
    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "遠隔試験管理ID取得処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestManageIdGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
// CWK2-0248PT2 修正開始
//                    + "B.A_ENSKN_ID"    // 遠隔試験管理ID
//                    + ", B.A_SKNJIS_CD" // 試験状態CD
//                    + ", B.A_SHORI_NO"  // 処理番号
//                    + ", A.A_XFER_ID"   // 情報転送装置ID
//                    + ", A.A_SOTI_ID"   // 監視装置ID
//                    + " FROM"
//                    + " E_REQUEST A" // 要求管理
//                    + ", E_REMSIKEN B" // 遠隔試験管理
//                    + " WHERE"
//                    + " A.A_SOTI_ID = ?" // 監視装置IDが合致
//                    + " AND"
//                    + " A.A_YOUKYU_SBT = ?" // 要求種別CDが"06"
//                    + " AND"
//                    + " A.A_ENSKN_ID = B.A_ENSKN_ID"; // 要求管理と遠隔試験管理を結合
                    + "A_ENSKN_ID"    // 遠隔試験管理ID
                    + ", A_SKNJIS_CD" // 試験状態CD
                    + ", A_SHORI_NO"  // 処理番号
                    + " FROM"
                    + " E_REMSIKEN" // 遠隔試験管理
                    + " WHERE"
                    + " A_ENSKN_ID"
                    + " IN ("
                    +     " SELECT "
                    +     " A_ENSKN_ID"
                    +     " FROM"
                    +     " E_REQUEST" // 要求管理
                    +     " WHERE"
                    +     " A_SOTI_ID = ?" // 監視装置IDが合致
                    +     " AND"
                    +     " A_YOUKYU_SBT = ?" // 要求種別CDが"06"
                    + " )"
                    + " FOR UPDATE";
// CWK2-0248PT2 修正終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteTestManageIdGetDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        RemoteTestManageIdGetBO paramBO = (RemoteTestManageIdGetBO) bo;
        int index = 0;
        ps.setString(++index, paramBO.getSotiId());
        ps.setInt(++index, paramBO.getYoukyuSbt());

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

        ArrayList lst = new ArrayList();
        // 検索結果は1レコードのみ
        if (rs.next()) {
            RemoteTestManageIdGetBO record = new RemoteTestManageIdGetBO();
            record.setEnsknId(rs.getLong("A_ENSKN_ID"));
            record.setSknjisCd(rs.getInt("A_SKNJIS_CD"));
            record.setShoriNo(rs.getString("A_SHORI_NO"));
            // CWK2-0248PT2 削除開始
            // record.setXferId(rs.getString("A_XFER_ID"));
            // record.setSotiId(rs.getString("A_SOTI_ID"));
            // CWK2-0248PT2 削除終了
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: RemoteTestManageIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */