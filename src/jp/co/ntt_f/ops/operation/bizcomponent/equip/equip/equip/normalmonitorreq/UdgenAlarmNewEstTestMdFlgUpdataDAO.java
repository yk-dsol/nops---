package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;
//III-V1-4 対応 追加開始
import java.sql.ResultSet;
//III-V1-4 対応 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報テーブル更新する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 野藤 香織
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public final class UdgenAlarmNewEstTestMdFlgUpdataDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmNewEstTestMdFlgUpdataDAO.java,v 1.3 2017/06/27 00:49:02 h-koike Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(UdgenAlarmNewEstTestMdFlgUpdataDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報テーブル更新機能";

    /**
     * ヒント句（LOCK）です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "UdgenAlarmNewEstTestMdFlgUpdataDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createUpdHint("", "UdgenAlarmNewEstTestMdFlgUpdataDAO");

    /**
     * LOCK用のSQL文です。
     */
    private String lockSQL;

    /**
     * 更新用の SQL 文です。
     */
    private String updateSQL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public UdgenAlarmNewEstTestMdFlgUpdataDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer lockBf = new StringBuffer();
        lockBf.append("SELECT ");
        lockBf.append(HINT_LOCK + " ");
        lockBf.append   ("A_KEIHO_ID  ");
        lockBf.append("FROM ");
        lockBf.append   (concatKanshiSchemaNm("E_KEIHO "));
        lockBf.append("WHERE ");
        lockBf.append   ("A_SOTI_ID = ? ");
        lockBf.append("FOR UPDATE NOWAIT ");
        lockSQL = lockBf.toString();

        StringBuffer upBf = new StringBuffer();
        upBf.append("UPDATE ");
        upBf.append(HINT + " ");
        upBf.append   (concatKanshiSchemaNm("E_KEIHO "));
        upBf.append("SET ");
        upBf.append   ("A_SINSETU_FLG = ?, ");
        upBf.append   ("A_REC_TIMESTAMP = SYSDATE, ");
        upBf.append   ("A_REC_UPDATE_ID = ? ");
        upBf.append("WHERE ");
        upBf.append   ("A_SOTI_ID = ? ");
        updateSQL = upBf.toString();
    }

    /**
     * <p>[概 要] 検索（LOCK）処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        //III-V1-4 対応 追加開始
        ResultSet rs = null;
        //III-V1-4 対応 追加終了
        
        KeihoBO keihoBO = (KeihoBO)bo;
        try {
            pstmt = conn.prepareStatement(lockSQL);
            pstmt.setString(1, keihoBO.getSotiId());
            //III-V1-4 対応 変更開始
            //pstmt.executeQuery();
            rs = pstmt.executeQuery();
            //III-V1-4 対応 変更開始

        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e){
                    writeWarningLog(e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }

    }

    /**
     * <p>[概 要] 更新処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        int count = 0;
        KeihoBO keihoBO = (KeihoBO)bo;
        try {
            pstmt = conn.prepareStatement(updateSQL);
            pstmt.setInt(1, keihoBO.getSinsetuFlg());
            pstmt.setString(2, keihoBO.getRecUpdateId());
            pstmt.setString(3, keihoBO.getSotiId());
            count = pstmt.executeUpdate();
         } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }

        return count;
    }

}

/*
 * $Log: UdgenAlarmNewEstTestMdFlgUpdataDAO.java,v $
 * Revision 1.3  2017/06/27 00:49:02  h-koike
 * III-V1-4 APポーティング：CDレビュー反映（ログ出力処理の追加）
 *
 */
