package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.update;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値追加DAOです。</p>
 * <p>[詳 細] BC呼出し。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 */
public class KanniThrhldWizInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値追加DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP = "";
    /**
     * ヒント句の作成です。
     */
    private static final String HINT
    = DBUtil.createSelHint(HINT_TMP, "KanniThrhldWizInsertDAO");

    /**
     * 簡易しきい値追加用のSQL文です。
     */
    private static final String SELECT_SQL =
        "INSERT "
        + HINT
        + " INTO E_KANNI_THRHLD"
        + "  (A_KANNI_SHIKII_ID,"
        + "  A_KANNI_SHIKII_NM,"
        + "  A_RENRAKU_NM,"
        + "  A_TUCHI_NM,"
        + "  A_END_YTI_TIME,"
        + "  A_TERM_TUCHI,"
        + "  A_BILL_ID,"
        + "  A_SOTI_ID,"
        + "  A_KEISOKU_CD,"
        + "  A_KANNI_KUBUN,"
        + "  A_KANNI_UP_VALUE,"
        + "  A_KANNI_DOWN_VALUE,"
        + "  A_KANNIN_UP_TIME,"
        + "  A_KANNIN_UP_KEIZOKU,"
        + "  A_KANNIN_DOWN_TIME,"
        + "  A_KANNIN_DOWN_KEIZOKU,"
        + "  A_KANNI_ITSUDATSU_VALUE,"
        + "  A_ITSUDATSU_FLG,"
        + "  A_KANNIN_STS_CD,"
        + "  A_REC_TIMESTAMP,"
        + "  A_REC_UPDATE_ID)"
        + " VALUES("
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  ?,"
        + "  null,"
        + "  ?,"
        + "  null,"
        + "  ?,"
        + "  null,"
        + "  0,"
        + "  0,"
        + "  sysdate,"
        + "  ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KanniThrhldWizInsertDAO(String userId) {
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

        // 簡易しきい値ウィザードの起動情報BOを使用
        KanniThrhldWizReqBO paramBO = (KanniThrhldWizReqBO) bo;

        // 簡易しきい値管理ID
        ps.setLong(1, paramBO.getKeyEnData().getKanniShikiiId());
        // 簡易しきい値名称
        ps.setString(2, paramBO.getKeyEnData().getKanniShikiiNm());
        // 連絡先
        ps.setString(3, paramBO.getKeyEnData().getRenrakuNm());
        // 通知内容
        ps.setString(4, paramBO.getKeyEnData().getTuchiNm());
        // 終了予定日時
        ps.setTimestamp(5, paramBO.getKeyEnData().getEndYtiTime());
        // 通知端末種別CD
        ps.setInt(6, paramBO.getKeyEnData().getTermTuchi());
        // ビルID
        ps.setString(7, paramBO.getKeyEnData().getBillId());
        // 監視装置ID
        ps.setString(8, paramBO.getKeyEnData().getSotiId());
        // 計測内容CD
        ps.setInt(9, paramBO.getKeyEnData().getKeisokuCd());
        // 簡易しきい値指定区分
        ps.setInt(10, paramBO.getKeyEnData().getKanniKubun());
        // 簡易しきい値上限値
        ps.setBigDecimal(11, paramBO.getKeyEnData().getKanniUpValue());
        // 簡易しきい値下限値
        ps.setBigDecimal(12, paramBO.getKeyEnData().getKanniDownValue());
        // 上限逸脱継続時間
        ps.setInt(13, paramBO.getKeyEnData().getKanniUpKeizoku());
        // 下限逸脱継続時間
        ps.setInt(14, paramBO.getKeyEnData().getKanninDownKeizoku());
        // レコード更新者
        ps.setString(15, paramBO.getUserId());

        return ps;
    }

}

/*
 * $Log: KanniThrhldWizInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
