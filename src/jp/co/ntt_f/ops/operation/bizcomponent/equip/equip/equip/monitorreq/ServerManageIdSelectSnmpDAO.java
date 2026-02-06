package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.ConctFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サーバ管理テーブルからサーバ管理ＩＤを取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0125MA 対応</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 * @author 2006/08/23 津崎 真一 CWK2-0125MA 故障対応
 */
public class ServerManageIdSelectSnmpDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerManageIdSelectSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サーバ管理ＩＤ取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ServerManageIdSelectSnmpDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
   public ServerManageIdSelectSnmpDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #createSql(jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append   ("A.A_SERVERM_ID ");   // サーバ管理ＩＤ
        sb.append("FROM ");
        sb.append   ("E_SERVER A ");
        sb.append("WHERE ");
// CWK2-0125MA 削除開始
        //sb.append   ("A.A_OPSSBT_CD = ? ");    // 東西ＯＰＣ識別ＣＤ
        //sb.append   ("AND ");
// CWK2-0125MA 削除終了
        sb.append   ("A.A_SERVER_SBT = ");
        sb.append           (ServerSbtConstants.MEDIATION).append(" ");   // サーバ種別  ⇒ 1：通信サーバ（固定）
        sb.append   ("AND ");
        sb.append   ("A.A_CONCT_FLG = ");
// CWK2-0125MA 修正開始
        //sb.append           (ConctFlgConstants.BKUP_RE).append(" ");    // 接続装置識別 ⇒ 2：簡易ＲＥ（固定）
        sb.append           (ConctFlgConstants.MURE_SNMP).append(" ");    // 接続装置識別 ⇒ 1：SNMP（固定）
// CWK2-0125MA 修正終了
        sb.append   ("AND ");
// CWK2-0125MA 修正開始
        //sb.append   ("A.A_SERVER_GRP_NO = ( ");
        sb.append   ("A.A_SERVERM_ID = ( ");
// CWK2-0125MA 修正終了
        sb.append                        ("(SELECT DISTINCT ");
// CWK2-0125MA 修正開始
        //sb.append                           ("D.A_SERVER_GRP_NO ");
        sb.append                           ("D.A_SERVERM_ID ");
// CWK2-0125MA 修正終了
        sb.append                        ("FROM ");
        sb.append                           ("E_CENTER_DIV B, ");  // センタ接続装置
        sb.append                           ("E_CENT_TUSIN C, ");  // センタ接続装置・通信サーバ管理
        sb.append                           ("E_SERVER D, ");       // サーバ管理
        sb.append                           ("ES_SOTI E ");         // 監視装置
        sb.append                        ("WHERE ");
        sb.append                           ("E.A_DATA_SAKUSEI_ID = ? AND ");  // データ作成要求管理ID
        sb.append                           ("B.A_BILL_ID = E.A_BILL_ID ");        // ビルID
        sb.append                           ("AND ");
        sb.append                           ("B.A_GENYOU_FLG = ");
        sb.append                                   (GenyouFlgConstants.FLAG_ON).append(" ");   // 現用フラグ
        sb.append                           ("AND ");
        sb.append                           ("B.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID "); // センタ接続装置ID
        sb.append                           ("AND ");
        sb.append                           ("C.A_IP_ADDRESS = D.A_IP_ADDRESS "); // IPアドレス
        sb.append                           ("AND ");
// CWK2-0125MA 修正開始
        //sb.append                           ("E.A_SOTI_ID = ? "); // 情報転送装置ID
        sb.append                           ("E.A_SOTI_ID = ? "); // 監視装置ID
// CWK2-0125MA 修正終了
        sb.append                           ("AND ");
        sb.append                           ("E.A_DATA_SA_FLG = ");
        sb.append                                   (DataSaFlgConstants.INSERT).append(") ");   // データ作成フラグ
        sb.append                        ("UNION ");
        sb.append                        ("(SELECT DISTINCT ");
// CWK2-0125MA 修正開始
        //sb.append                           ("D.A_SERVER_GRP_NO ");
        sb.append                           ("D.A_SERVERM_ID ");
// CWK2-0125MA 修正終了
        sb.append                        ("FROM ");
        sb.append                           ("E_XFER B, ");        // 情報転送装置
        sb.append                           ("E_CENT_TUSIN C, ");  // センタ接続装置・通信サーバ管理
        sb.append                           ("E_SERVER D, ");       // サーバ管理
        sb.append                           ("ES_SOTI E ");         // 監視装置
        sb.append                        ("WHERE ");
        sb.append                           ("E.A_DATA_SAKUSEI_ID = ? AND ");  // データ作成要求管理ID
        sb.append                           ("B.A_BILL_ID = E.A_BILL_ID ");        // ビルID
        sb.append                           ("AND ");
        sb.append                           ("B.A_GENYOU_FLG = ");
        sb.append                                   (GenyouFlgConstants.FLAG_ON).append(" ");   // 現用フラグ
        sb.append                           ("AND ");
        sb.append                           ("B.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID "); // センタ接続装置ID
        sb.append                           ("AND ");
        sb.append                           ("C.A_IP_ADDRESS = D.A_IP_ADDRESS "); // IPアドレス
        sb.append                           ("AND ");
// CWK2-0125MA 修正開始
        //sb.append                           ("E.A_SOTI_ID = ? "); // 情報転送装置ID
        sb.append                           ("E.A_SOTI_ID = ? "); // 監視装置ID
// CWK2-0125MA 修正終了
        sb.append                           ("AND ");
        sb.append                           ("E.A_DATA_SA_FLG = ");
        sb.append                                   (DataSaFlgConstants.INSERT).append(") ");   // データ作成フラグ
        sb.append                        ("UNION ");
        sb.append                        ("(SELECT DISTINCT ");
// CWK2-0125MA 修正開始
        //sb.append                           ("D.A_SERVER_GRP_NO ");
        sb.append                           ("D.A_SERVERM_ID ");
// CWK2-0125MA 修正終了
        sb.append                        ("FROM ");
        sb.append                           ("E_XFERUNIT B, ");    // 情報転送装置ユニット
        sb.append                           ("E_CENT_TUSIN C, ");  // センタ接続装置・通信サーバ管理
        sb.append                           ("E_SERVER D, ");       // サーバ管理
        sb.append                           ("ES_SOTI E ");         // 監視装置
        sb.append                        ("WHERE ");
        sb.append                           ("E.A_DATA_SAKUSEI_ID = ? AND ");  // データ作成要求管理ID
        sb.append                           ("B.A_BILL_ID = E.A_BILL_ID ");        // ビルID
        sb.append                           ("AND ");
        sb.append                           ("B.A_GENYOU_FLG = ");
        sb.append                                   (GenyouFlgConstants.FLAG_ON).append(" ");   // 現用フラグ
        sb.append                           ("AND ");
        sb.append                           ("B.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID "); // センタ接続装置ID
        sb.append                           ("AND ");
        sb.append                           ("C.A_IP_ADDRESS = D.A_IP_ADDRESS "); // IPアドレス
        sb.append                           ("AND ");
// CWK2-0125MA 修正開始
        //sb.append                           ("E.A_SOTI_ID = ? "); // 情報転送装置ID
        sb.append                           ("E.A_SOTI_ID = ? "); // 監視装置ID
// CWK2-0125MA 修正終了
        sb.append                           ("AND ");
        sb.append                           ("E.A_DATA_SA_FLG = ");
        sb.append                                   (DataSaFlgConstants.INSERT).append(") ");   // データ作成フラグ
        sb.append                        ("UNION ");
        sb.append                        ("(SELECT DISTINCT ");
// CWK2-0125MA 修正開始
        //sb.append                           ("E.A_SERVER_GRP_NO ");
        sb.append                           ("E.A_SERVERM_ID ");
// CWK2-0125MA 修正終了
        sb.append                        ("FROM ");
        sb.append                           ("E_SOTI B, ");        // 監視装置
        sb.append                           ("E_XFER C, ");        // 情報転送装置
        sb.append                           ("E_CENT_TUSIN D, ");  // センタ接続装置・通信サーバ管理
        sb.append                           ("E_SERVER E, ");       // サーバ管理
        sb.append                           ("ES_SOTI F ");         // 監視装置
        sb.append                        ("WHERE ");
        sb.append                           ("F.A_DATA_SAKUSEI_ID = ? AND ");  // データ作成要求管理ID
        sb.append                           ("B.A_BILL_ID = F.A_BILL_ID ");        // ビルID
        sb.append                           ("AND ");
        sb.append                           ("B.A_SOTI_IF_CD != ");
        sb.append                                   (SotiIfCdConstants.SNMP).append(" ");  // 設備I/F種別
        sb.append                           ("AND ");
        sb.append                           ("B.A_GENYOU_FLG = ");
        sb.append                                   (GenyouFlgConstants.FLAG_ON).append(" ");   // 現用フラグ
        sb.append                           ("AND ");
        sb.append                           ("B.A_XFER_ID = C.A_XFER_ID "); // 情報転送装置ID
        sb.append                           ("AND ");
        sb.append                           ("C.A_CENTER_DIV_ID = D.A_CENTER_DIV_ID "); // センタ接続装置ID
        sb.append                           ("AND ");
        sb.append                           ("C.A_GENYOU_FLG = ");
        sb.append                                   (GenyouFlgConstants.FLAG_ON).append(" ");   // 現用フラグ
        sb.append                           ("AND ");
        sb.append                           ("D.A_IP_ADDRESS = E.A_IP_ADDRESS "); // IPアドレス
        sb.append                           ("AND ");
// CWK2-0125MA 修正開始
        //sb.append                           ("F.A_SOTI_ID = ? "); // 情報転送装置ID
        sb.append                           ("F.A_SOTI_ID = ? "); // 監視装置ID
// CWK2-0125MA 修正終了
        sb.append                           ("AND ");
        sb.append                           ("F.A_DATA_SA_FLG = ");
        sb.append                                   (DataSaFlgConstants.INSERT).append(") )");   // データ作成フラグ
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #setParameter(java.sql.PreparedStatement, jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        DataSakuseiBO paramBO = (DataSakuseiBO)bo;
        int i = 0;
// CWK2-0125MA 削除行
        //ps.setInt(++i, paramBO.getOpcSbtCd());         // 東西ＯＰＣ識別ＣＤ
        ps.setLong(++i, paramBO.getDataSakuseiId());   // データ作成要求管理ID
        ps.setString(++i, paramBO.getDataSatblId());   // データ作成対象ID
        ps.setLong(++i, paramBO.getDataSakuseiId());   // データ作成要求管理ID
        ps.setString(++i, paramBO.getDataSatblId());   // データ作成対象ID
        ps.setLong(++i, paramBO.getDataSakuseiId());   // データ作成要求管理ID
        ps.setString(++i, paramBO.getDataSatblId());   // データ作成対象ID
        ps.setLong(++i, paramBO.getDataSakuseiId());   // データ作成要求管理ID
        ps.setString(++i, paramBO.getDataSatblId());   // データ作成対象ID

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #getResult(java.sql.ResultSet)
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();

        while (rs.next()) {
            EServerBO eServerBO = new EServerBO();
            eServerBO.setServerManageId(rs.getBigDecimal("A_SERVERM_ID"));

            list.add(eServerBO);
        }

        return list;
    }

}

/*
 * $Log: ServerManageIdSelectSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
