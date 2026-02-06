package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成更新イベントテーブルに追加するクラスです。</p>
 * <p>[詳 細] E_DATA_SA_EVENTテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EDataSaEventInsertDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EDataSaEventInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成更新イベントテーブル追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EDataSaEventInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EDataSaEventInsertDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SA_EVENT "));
        bf.append("( ");
        bf.append   ("A_DATA_SA_EVENT_ID, ");
        bf.append   ("A_DATA_SAKUSEI_ID, ");
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_KANSI_IRAI_ID, ");
        bf.append   ("A_DATA_SASBT_CD, ");
        bf.append   ("A_DATA_SATBL_ID, ");
        bf.append   ("A_DATA_SAKBN_CD, ");
        bf.append   ("A_BILL_ID, ");
        bf.append   ("A_XFER_ID, ");
        bf.append   ("A_SOTI_ID, ");
        bf.append   ("A_KEIHOU_CD, ");
        bf.append   ("A_KEIHOUSBT_CD, ");
        bf.append   ("A_KEIHO_SIBT_CD, ");
        bf.append   ("A_KEIHO_SIST_CD, ");
        bf.append   ("A_REC_TIMESTAMP, ");
        bf.append   ("A_REC_UPDATE_ID) ");
        bf.append("VALUES( ");
        bf.append   ("A_DATA_SA_EVENT_ID_SEQ.NEXTVAL, ");   // シーケンス
        bf.append   ("?, ");           // データ作成要求管理ＩＤ
        bf.append   ("?, ");           // データ作成要求ＩＤ
        bf.append   ("?, ");           // 監視依頼ＩＤ
        bf.append   ("?, ");           // データ作成識別ＣＤ
        bf.append   ("?, ");           // データ作成対象ＩＤ
        bf.append   ("?, ");           // データ反映区分ＣＤ
        bf.append   ("?, ");           // ビルＩＤ
        bf.append   ("?, ");           // 情報転送装置ＩＤ
        bf.append   ("?, ");           // 監視装置ＩＤ
        bf.append   ("?, ");           // 警報内容ＣＤ
        bf.append   ("?, ");           // 警報種別ＣＤ
        bf.append   ("?, ");           // 警報識別ＣＤ
        bf.append   ("?, ");           // 警報識別詳細ＣＤ
        bf.append   ("SYSDATE, ");     // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("') ");  // レコード更新者
        insertSql = bf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement ps = null;
        int count = 0;
        int index = 0;

        EDataSaEventBO reqBo = (EDataSaEventBO)bo;

        try {
            ps = conn.prepareStatement(insertSql);
            PreparedStatementWrap psw = new PreparedStatementWrap(ps);

            psw.setLong(++index, reqBo.getDataSakuseiId());      // データ作成要求管理ＩＤ
            psw.setLong(++index, reqBo.getDataSaId());           // データ作成要求ＩＤ
            psw.setLong(++index, reqBo.getKansiIraiId());        // 監視依頼ＩＤ
            psw.setInt(++index, reqBo.getDataSasbtCd());         // データ作成識別ＣＤ
            psw.setString(++index, reqBo.getDataSatblId());      // データ作成対象ＩＤ
            psw.setLongNull(++index, reqBo.getDataSakbnCd());    // データ反映区分ＣＤ
            psw.setString(++index, reqBo.getBillId());           // ビルＩＤ
            psw.setString(++index, reqBo.getXferId());           // 情報転送装置ＩＤ
            psw.setString(++index, reqBo.getSotiId());           // 監視装置ＩＤ
            psw.setIntNull(++index, reqBo.getKeihouCd());        // 警報内容ＣＤ
            psw.setIntNull(++index, reqBo.getKeihousbtCd());     // 警報種別ＣＤ
            psw.setIntNull(++index, reqBo.getKeihoSibtCd());     // 警報識別ＣＤ
            psw.setIntNull(++index, reqBo.getKeihoSistCd());     // 警報識別詳細ＣＤ

            count = ps.executeUpdate();

        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

}

/*
 * $Log: EDataSaEventInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
