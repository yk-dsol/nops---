package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測要求管理登録永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/8 CWK2-0305PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/3/8 藤本 薫 CWK2-0305PT バグ修正
 */
final class FixtimeMeasReqContRegiDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasReqContRegiDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "FixtimeMeasReqContRegiDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測要求管理登録";

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + " INTO E_TEIIJ_REQ"
                    + " ("
                    + " A_TEIJI_REQ_ID"
                    + ", A_TEIJI_YOUKYU_ID"
                    + ", A_JYOTAISBT_FLG"
                    + ", A_TEIJI_SCHE_ID"
                    // CWK2-0305PT 追加行
                    + ", A_CENTER_DIV_ID"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ") VALUES ("
                    // CWK2-0305PT 修正行
                    // + " ?, ?, ?, ?, SYSDATE, ?"
                    + " ?, ?, ?, ?, ?, SYSDATE, ?"
                    + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasReqContRegiDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        FixtimeMeasReqContRegiBO paramBO = (FixtimeMeasReqContRegiBO) bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        int index = 0;
        psw.setLong(++index, paramBO.getTeijiReqId()); // 定時計測要求管理ID
        psw.setLongNull(++index, paramBO.getTeijiYoukyuId()); // 定時計測要求ID
        psw.setInt(++index, paramBO.getJyotaisbtFlg()); // 状態種別フラグ
        psw.setLong(++index, paramBO.getTeijiScheId()); // 定時計測スケジュールID
        // CWK2-0305PT 追加行
        psw.setString(++index, paramBO.getCenterDivId()); // センタ接続装置ID
        psw.setString(++index, paramBO.getRecUpdateId()); // レコード更新者
        return ps;
    }

}

/*
 * $Log: FixtimeMeasReqContRegiDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */