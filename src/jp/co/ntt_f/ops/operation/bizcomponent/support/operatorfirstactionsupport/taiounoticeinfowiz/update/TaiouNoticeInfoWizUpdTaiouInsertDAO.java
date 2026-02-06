package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.update;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応分類条件追加DAOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 富永　賢士 初版
 */
public class TaiouNoticeInfoWizUpdTaiouInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizUpdTaiouInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応分類追加DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_TMP = "";

    /**
     * ヒント句の作成です。
     */
    private static final String HINT =
        DBUtil.createInsHint(HINT_TMP, "TaiouSysalmWizUpdTaiouInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =
        "INSERT INTO"
        + HINT
        + " E_TAIOUBUNRUI_SET_JO"
        + " (A_TAIOUBUNRUI_REC_ID,"
        + " A_TAIOUBUNRUI_JOKEN_ID,"
        + " A_TAIOUBUNRUI_JOKEN_NM,"
        + " A_TAIOUBUNRUI_CD,"
        + " A_JOKEN_KBN,"
        + " A_SISNKAI_BILL_CDW,"
        + " A_SISNKAI_SOT_CDW,"
        + " A_SOTIGN_CDW,"
        + " A_SOTISBT_CDW,"
        + " A_BILL_IDW,"
        + " A_SOTI_IDW,"
        + " A_KEIHOUSBT_CDW,"
        + " A_KEIHOU_CDW,"
        + " A_KEIHO_SIBT_CDW,"
        + " A_KEIHO_SIST_CDW,"
        + " A_REC_TIMESTAMP,"
        + " A_REC_UPDATE_ID)"
        + " VALUES("
        + " A_TAIOUBUNRUI_REC_ID_SEQ.NEXTVAL,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " sysdate,"
        + " ? )";

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return INSERT_SQL;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TaiouNoticeInfoWizUpdTaiouInsertDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        //BOの作成
        TaiouNoticeInfoWizReqBO reqBO = (TaiouNoticeInfoWizReqBO)bo;

        // SQLのパラメータ
        // 対応分類条件ＩＤ
        ps.setLong(1,    reqBO.getKeyData().getJokenId());
        // 対応分類条件名称
        ps.setString(2,  reqBO.getKeyData().getJokenNm());
        // 対応分類ＣＤ
        ps.setLong(3,    reqBO.getKeyData().getTaioubunruiCdAlmId());
        // 条件区分
        ps.setInt(4,     reqBO.getKeyData().getJokenKbn());
        // ビル資産管理会社ＣＤ
        ps.setInt(5,     reqBO.getKeyData().getSisnkaiBillCdw());
        // 装置資産管理会社ＣＤ
        ps.setInt(6,     reqBO.getKeyData().getSisnkaiSotCdw());
        // 装置群ＣＤ
        ps.setInt(7,     reqBO.getKeyData().getSotignCdw());
        // 装置種別群ＣＤ
        ps.setInt(8,     reqBO.getKeyData().getSotisbtCdw());
        // ビルＩＤ
        ps.setString(9,  reqBO.getKeyData().getBillIdw());
        // 監視装置ＩＤ
        ps.setString(10, reqBO.getKeyData().getSotiIdw());
        // 警報種別ＣＤ
        ps.setInt(11,    reqBO.getKeyData().getKeihousbtCdw());
        // 警報内容ＣＤ
        ps.setInt(12,    reqBO.getKeyData().getKeihouCdw());
        // 警報識別ＣＤ
        ps.setInt(13,    reqBO.getKeyData().getKeihoSibtCdw());
        // 警報識別詳細ＣＤ
        ps.setInt(14,    reqBO.getKeyData().getKeihoSistCdw());
        // ユーザＩＤ
        ps.setString(15, reqBO.getUserId());

        return ps;
    }
}

/*
 * $Log: TaiouNoticeInfoWizUpdTaiouInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
