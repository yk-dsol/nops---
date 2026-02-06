package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0126PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkUpdateDAO;
//CWK2-0126PT2 修正終了

/**
 * <p>[概 要] 統制排他画面更新処理DAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/13 CWK2-0126PT2 バグ対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 笹本 雅也
 * @author 2006/6/13 戸谷 孝太郎 CWK2-0126PT2 バグ修正
 * @see AbstractDblinkUpdateDAO
 */
//CWK2-0126PT2 修正開始
//public final class UpdateCtrlExclusDAO extends AbstractUpdateDAO {
public final class UpdateCtrlExclusDAO extends AbstractDblinkUpdateDAO {
//CWK2-0126PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateCtrlExclusDAO.java,v 1.3 2017/06/26 09:47:14 chin Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "統制排他制御更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public UpdateCtrlExclusDAO() {
         super(FUNCTION_NAME, null);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 検索結果を取得するのではなく、行ロックを掛ける事と
     * 端末管理IDが未設定かどうかを見る為だけのSQLです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        CtrlExclusBO sbo = (CtrlExclusBO)bo;

        //CWK2-0126PT2 修正開始
//        sb.append("UPDATE ");
//        sb.append(DBUtil.createUpdHint(" ", this.getClass().getName()) + " ");
//        sb.append("E_TOUSEI_HAITA" + sbo.getDblinkNm());
//        if (sbo.getProcCd() == CtrlExclusBO.CANCELPROC) {
//            sb.append(" SET A_TERM_ID = NULL, ");
//        } else {
//            sb.append(" SET A_TERM_ID = ?, ");
//        }
//        sb.append(" A_REC_TIMESTAMP = SYSDATE, ");
//        sb.append(" A_REC_UPDATE_ID = ? ");
//        sb.append("WHERE A_GAMEN_KINOU_CD = ? ");

        sb.append("UPDATE ");
        sb.append(DBUtil.createUpdHint("", this.getClass().getName()) + " ");
        sb.append("E_TOUSEI_HAITA");
        if (sbo.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }
        // 統制権限の取得である場合
        if (sbo.getProcCd() == CtrlExclusBO.GETPROC) {
            sb.append(" SET A_TERM_ID = ?, ");

        // 統制権限の返却である場合
        } else {
            sb.append(" SET A_TERM_ID = NULL, ");
        }
        sb.append("A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("A_REC_UPDATE_ID = ? ");

        sb.append("WHERE ");
        sb.append("A_GAMEN_KINOU_CD = ? ");
        //CWK2-0126PT2 修正終了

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
        CtrlExclusBO bo = (CtrlExclusBO)ibo;

        int index = 1;
        if (bo.getProcCd() == CtrlExclusBO.GETPROC) {
            ps.setString(index++, bo.getTermId());
        }
        ps.setString(index++, bo.getRecUpdateId());
        ps.setInt(index++, bo.getGamenCd());

        return ps;
    }
}

/*
 * $Log: UpdateCtrlExclusDAO.java,v $
 * Revision 1.3  2017/06/26 09:47:14  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
