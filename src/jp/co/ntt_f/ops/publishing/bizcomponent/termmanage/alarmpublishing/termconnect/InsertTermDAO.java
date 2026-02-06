package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkInsertDAO;

/**
 * <p>[概 要] 端末管理へ、端末を登録します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/07 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 戸谷 孝太郎
 * @author 2017/06/07 田頭 翼 III-V1-5-1 変更
 * @see AbstractDblinkInsertDAO
 */
public final class InsertTermDAO extends AbstractDblinkInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertTermDAO.java,v 1.6 2017/06/23 07:26:32 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理登録処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertTermDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        TerminalBO param = (TerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT  ");
        sb.append(DBUtil.createInsHint("", "InsertTermDAO"));
        sb.append("INTO  ");
        sb.append("E_TERM");
        if (param.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }

        sb.append(" (A_TERM_SBT_ID, ");
        sb.append("A_TERM_ID, ");
        sb.append("A_TERM_NM, ");
        sb.append("A_USERKBN_CD, ");
        sb.append("A_KTERM_SBT, ");
        sb.append("A_IP_ADDRESS, ");
        sb.append("A_YOBI_TERM_ID, ");
        sb.append("A_YOBI_TERM_SW_CD, ");
        // III-V1-5-1 修正開始
        // if (!param.getReverseOpcAccessFlg()) {
        //     sb.append("A_INIT_LOAD_KBN_CD, ");
        // }
        sb.append("A_INIT_LOAD_KBN_CD, ");
        // III-V1-5-1 修正終了
        sb.append("A_KANSI_FLG, ");
        sb.append("A_TERM_POS_CD, ");
        sb.append("A_USER_ID, ");
        sb.append("A_REC_TIMESTAMP, ");
        sb.append("A_REC_UPDATE_ID)");

        sb.append("VALUES ( ");
        sb.append("A_TERM_SBT_ID_SEQ.NEXTVAL");
        if (param.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }
        sb.append(", ?, ");
        sb.append("?, ");
        sb.append("?, ");
        sb.append("?, ");
        sb.append("?, ");
        sb.append("?, ");
        if (param.getYobiTermSwId() != PublishingConstants.DB_INT_NULL) {
            sb.append("?, ");

        } else {
            sb.append("NULL, ");
        }
        // III-V1-5-1 修正開始
        // if (!param.getReverseOpcAccessFlg()) {
        //     sb.append("?, ");
        // }
        sb.append("?, ");
        // III-V1-5-1 修正終了
        sb.append("?, ");
        sb.append("?, ");
        sb.append("?, ");
        sb.append("SYSDATE, ");
        sb.append("?) ");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;

        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getTermNm());
        ps.setInt(index++, param.getTermSbt());
        ps.setInt(index++, param.getKtermSbt());
        ps.setString(index++, param.getIpAddress());
        ps.setString(index++, param.getYobiTermId());
        if (param.getYobiTermSwId() != PublishingConstants.DB_INT_NULL) {
            ps.setInt(index++, param.getYobiTermSwId());
        }
        // III-V1-5-1 修正開始
        // if (!param.getReverseOpcAccessFlg()) {
        //     ps.setInt(index++, param.getInitLoadKbnCd());
        // }
        ps.setInt(index++, param.getInitLoadKbnCd());
        // III-V1-5-1 修正終了
        ps.setInt(index++, param.getKansiFlg());
        ps.setInt(index++, param.getTermPosCd());
        ps.setString(index++, param.getUserId());
        ps.setString(index++, param.getRecUpdateId());

        return ps;
    }
}

/*
 * $Log: InsertTermDAO.java,v $
 * Revision 1.6  2017/06/23 07:26:32  t.tagashira
 * コーディング完了
 * JavaDocの内容を修正
 *
 */