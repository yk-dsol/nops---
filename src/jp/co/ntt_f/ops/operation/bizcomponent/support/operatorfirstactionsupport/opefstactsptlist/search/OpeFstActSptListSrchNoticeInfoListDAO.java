package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.search;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NoticeInfoCancelConstants;
import jp.co.ntt_f.ops.common.constants.TermTuchiConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム一覧検索DAOです。</p>
 * <p>[詳 細] DAO起動。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 富永　賢士 初版
 */

public class OpeFstActSptListSrchNoticeInfoListDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchNoticeInfoListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム一覧検索DAO";

    /**
     * プログラム名です。
     */
    private static final String PROGRAM_NAME = "OpeFstActSptListSrchNoticeInfoListDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP =
        "INDEX(E_SYALM E_SYALM_N1) ";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT =
        DBUtil.createSelHint(HINT_TMP, PROGRAM_NAME);

    /**
     * アラーム一覧検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " A_ALM_ID,"
        + " A_ALM_YUSEN,"
        + " A_ALM_NM,"
        + " A_RENRAKU_NM,"
        + " A_ALM_NAIYO,"
        + " A_ALM_TUCHI_TIME,"
        + " A_TUCHI_INTV,"
        + " A_TUCHI_KAIJO,"
        + " A_TERM_TUCHI "
        + " FROM"
        + " E_SYALM"
        + " ORDER BY"
        + " A_ALM_YUSEN";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeFstActSptListSrchNoticeInfoListDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        return SELECT_SQL;

    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

         // パラメータなし
         return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                // アラーム条件一覧リストBO
                OpeFstActSptListNoticeInfoListBO row = new OpeFstActSptListNoticeInfoListBO();

                // SQL取得結果設定
                row.setAlmID(rsWrap.getLong("A_ALM_ID"));
                row.setAlmYusen(rsWrap.getInt("A_ALM_YUSEN"));
                row.setAlmNm(rsWrap.getString("A_ALM_NM"));
                row.setRenrakuNm(rsWrap.getString("A_RENRAKU_NM"));
                row.setAlmNaiyo(rsWrap.getString("A_ALM_NAIYO"));
                row.setAlmTuchiTime(rsWrap.getInt("A_ALM_TUCHI_TIME"));
                // 通知開始時間
                int time = row.getAlmTuchiTime();
                if (time <= 0) {
                    row.setAlmTuchiTimeDisp("警報発生");
                } else if (time <= 59) {
                    row.setAlmTuchiTimeDisp("警報発生" + getFormatNum(time, 2) + "分経過");
                } else {
                    int hour   = time / 60;
                    int minute = time % 60;
                    row.setAlmTuchiTimeDisp("警報発生" + getFormatNum(hour, 3) + "時間"
                                            + getFormatNum(minute, 2) + "分経過");
                }
                // 繰り返し通知間隔
                row.setTuchiIntv(rsWrap.getInt("A_TUCHI_INTV"));
                time = row.getTuchiIntv();
                if (time <= 0) {
                    row.setTuchiIntvDisp("繰り返しなし");
                } else if (time <= 59) {
                    row.setTuchiIntvDisp(getFormatNum(time, 2) + "分毎繰り返し");
                } else {
                    int hour   = time / 60;
                    int minute = time % 60;
                    row.setTuchiIntvDisp(getFormatNum(hour, 3) + "時間"
                                            + getFormatNum(minute, 2) + "分毎繰り返し");
                }
                // 通知解除条件
                row.setTuchiKaijo(rsWrap.getInt("A_TUCHI_KAIJO"));
                if (row.getTuchiKaijo() == NoticeInfoCancelConstants.FLG_OFF) {
                    row.setTuchiKaijoDisp("解除無し");
                } else if (row.getTuchiKaijo() == NoticeInfoCancelConstants.FLG_ON) {
                    row.setTuchiKaijoDisp("警報復旧で解除");
                }
                // 通知端末種別
                row.setTermTuchi(rsWrap.getInt("A_TERM_TUCHI"));
                if (row.getTermTuchi() == TermTuchiConstants.MONITORING) {
                    row.setTermTuchiDisp("監視端末");
                } else if (row.getTermTuchi() == TermTuchiConstants.CONTROL) {
                    row.setTermTuchiDisp("統制措置者端末");
                } else if (row.getTermTuchi() == TermTuchiConstants.MONITORING_CONTROL) {
                    row.setTermTuchiDisp("監視端末\n統制措置者端末");
                }

                // リストにSQL取得結果を追加する
                list.add(row);
            }
        }
        return list;
    }

    /**
     * <p>[概 要] スペース自動追加を行います。</p>
     * <p>[詳 細] 編集対象を桁数で半角スペース埋めします。</p>
     *            桁数2,3以外の場合、編集しません。
     * <p>[備 考] 特にありません。</p>
     * @param value 編集対象
     * @param digit 桁数
     * @return　編集結果
     */
    private String getFormatNum(int value, int digit) {
        if (digit == 2) {
            if (value < 10) {
                return " " + String.valueOf(value);
            } else {
                return String.valueOf(value);
            }
        } else if (digit == 3) {
            if (value < 10) {
                return "  " + String.valueOf(value);
            } else if (value < 100) {
                return " " + String.valueOf(value);
            } else {
                return String.valueOf(value);
            }
        }
        return String.valueOf(value);
    }
}

/*
 * $Log: OpeFstActSptListSrchNoticeInfoListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
