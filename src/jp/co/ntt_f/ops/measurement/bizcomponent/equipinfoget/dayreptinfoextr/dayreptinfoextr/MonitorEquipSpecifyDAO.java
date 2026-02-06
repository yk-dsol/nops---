package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置特定処理クラスです。</p>
 * <p>[詳 細] 監視装置情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
final class MonitorEquipSpecifyDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: MonitorEquipSpecifyDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorEquipSpecifyDAO.class);

    /**
     * 監視装置特定処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "監視装置特定処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MonitorEquipSpecifyDAO");

    /**
     * WHERE句です。
     */
    private static final String WHERE =
                  " AND  KEN.A_KEISOKU_CD(+) = KE.A_KEISOKU_CD"      // 計測内容CD
                + " AND  KET.A_KEISOKUTANI_CD(+) = KE.A_KEISOKUTANI_CD" // 計測単位CD
                + " AND  SO.A_SOTI_ID = ?"                           // 監視装置ID
                + " AND  SO.A_GENYOU_FLG = ?"                        // 現用フラグ
                + " AND  ST.A_FLOOR_CD(+) = SO.A_FLOOR_CD"           // 設置フロアCD
                + " AND  KI.A_BILL_ID = SO.A_BILL_ID"                // ビルID
                + " AND  KI.A_GENYOU_FLG = ?"                        // 現用フラグ
                + " AND  SIB.A_SISNKAI_CD = KI.A_SISNKAI_CD"         // 資産管理会社CD
                + " AND  SIB.A_GENYOU_FLG = ?"                       // 現用フラグ
                + " AND  SIS.A_SISNKAI_CD = SO.A_SISNKAI_CD"         // 資産管理会社CD
                + " AND  SIS.A_GENYOU_FLG = ?";                      // 現用フラグ

    /**
     * SELECT文です。
     */
    private static final String SQL = "SELECT "
                + HINT
                + " KE.A_SOTI_ID,"               // 監視装置ＩＤ
                + " NVL(KE.A_KEISOKU_NO,0) A_KEISOKU_NO,"  // 計測端子番号
                + " NVL(KE.A_KEISOKUTANSISBT_CD, 1) A_KEISOKUTANSISBT_CD," // 計測端子種別ＣＤ
                + " KE.A_KEISOKU_CD,"            // 計測内容ＣＤ
                + " KE.A_KEISOKUTANI_CD,"        // 計測単位ＣＤ
                + " NVL(KE.A_HOSEI, 0) A_HOSEI," // 補正値
                + " KE.A_BAIRITU,"               // 倍率
                + " KE.A_TEIKAKU,"               // 定格容量値
                + " KEN.A_KEISOKU_NM,"           // 計測内容名称
                + " KET.A_KEISOKUTANI_NM,"       // 計測単位名称
                + " NVL(KET.A_KYOKUSEI, '0') A_KYOKUSEI," // 極性
                + " SO.A_KSOUCHI_RID,"           // 監視装置履歴ＩＤ
                + " SO.A_SITEN_CD,"              // ブロック支店ＣＤ
                + " SO.A_EIGYO_CD,"              // 県域支店ＣＤ
                + " SO.A_SC_CD,"                 // サービスセンタＣＤ
                + " SO.A_BILL_ID,"               // ビルＩＤ
                + " SO.A_FLOOR_CD,"              // 設置フロアＣＤ
                + " SO.A_SISNKAI_CD,"            // 資産管理会社ＣＤ
                + " SO.A_SISNJGSH_CD,"           // 資産管理事業所ＣＤ
                + " SO.A_SISNJGHB_CD,"           // 資産管理事業本部ＣＤ
                + " SO.A_SISNJGBU_CD,"           // 資産管理事業部ＣＤ
                + " SO.A_SINSETU_FLG,"           // 新設中試験モードフラグ
                + " TO_CHAR(SO.A_UNYO_FROM_DT, 'YYYYMMDDHH24MISS') A_UNYO_FROM_DT," // 運用開始日時
                + " ST.A_FLOOR_NM,"              // 設置フロア名称
                + " KI.A_BILL_RID,"              // ビル履歴ＩＤ
                + " SIB.A_SISNKAI_RID A_SISNKAI_BK_RID," // 資産管理会社履歴ＩＤ（ビル）
                + " SIS.A_SISNKAI_RID A_SISNKAI_SO_RID"  // 資産管理会社履歴ＩＤ（装置）
                + " FROM"
                + " E_KEISOKU KE,"               // 計測
                + " E_KEISOKUNAIYO KEN,"         // 計測内容
                + " E_KEISOKU_TANI KET,"         // 計測単位
                + " E_SOTI SO,"                  // 監視装置
                + " E_STFOOR ST,"                // 設置フロア
                + " E_KIKIBILL KI,"              // ビル
                + " E_SISNKAI SIB,"              // 資産管理会社
                + " E_SISNKAI SIS";              // 資産管理会社

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MonitorEquipSpecifyDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 監視装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        TargetInfoJudgeReqBO reqBO = (TargetInfoJudgeReqBO)bo;
        StringBuffer sql = new StringBuffer(SQL);
        sql.append(" WHERE KE.A_SOTI_ID = ?");
        if (reqBO.getOid() == null || reqBO.getOid().equals("")) {
            // OIDが未設定の場合
            // 検索条件に計測端子番号を設定
            sql.append(" AND KE.A_KEISOKU_NO = ?");
        } else {
            // 検索条件にOIDを設定
            sql.append(" AND KE.A_OID = ?");
        }
        sql.append(WHERE);
        return sql.toString();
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

        TargetInfoJudgeReqBO reqBO = (TargetInfoJudgeReqBO)bo;
        int index = 0;
        ps.setString(++index, reqBO.getSotiId());   // 監視装置ID

        if (reqBO.getOid() == null || reqBO.getOid().equals("")) {
            // OIDが未設定の場合

            ps.setInt(++index, reqBO.getKeisokuNo());   // 計測端子番号
        } else {

            ps.setString(++index, reqBO.getOid());      // OID
        }
        ps.setString(++index, reqBO.getSotiId());       // 監視装置ID
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用フラグ（監視装置）
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用フラグ（ビル）
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用フラグ（資産管理会社（ビル））
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON); // 現用フラグ（資産管理会社（装置））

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

        ArrayList list = new ArrayList();
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            MonitorEquipSpecifyBO rec;
            if (rs.next()) {
                rec = new MonitorEquipSpecifyBO();

                // 監視装置IDを設定
                rec.setSotiId(rsWrap.getString("A_SOTI_ID"));
                // 計測端子番号を設定
                rec.setKeisokuNo(rsWrap.getIntNull("A_KEISOKU_NO"));
                // 計測端子種別CDを設定
                rec.setKeisokutansisbtCd(rsWrap.getIntNull("A_KEISOKUTANSISBT_CD"));
                // 計測内容CDを設定
                rec.setKeisokuCd(rsWrap.getInt("A_KEISOKU_CD"));
                // 計測単位CDを設定
                rec.setKeisokutaniCd(rsWrap.getIntNull("A_KEISOKUTANI_CD"));
                // 補正値を設定
                rec.setHosei(rsWrap.getBigDecimal("A_HOSEI"));
                // 倍率を設定
                rec.setBairitu(rsWrap.getBigDecimal("A_BAIRITU"));
                // 定格容量値を設定
                rec.setTeikaku(rsWrap.getBigDecimal("A_TEIKAKU"));
                // 計測内容名称を設定
                rec.setKeisokuNm(rsWrap.getString("A_KEISOKU_NM"));
                // 計測単位名称を設定
                rec.setKeisokutaniNm(rsWrap.getString("A_KEISOKUTANI_NM"));
                // 極性を設定
                rec.setKyokusei(rsWrap.getString("A_KYOKUSEI"));
                // 監視装置履歴IDを設定
                rec.setKsouchiRid(rsWrap.getLong("A_KSOUCHI_RID"));
                // ブロック支店CDを設定
                rec.setSitenCd(rsWrap.getInt("A_SITEN_CD"));
                // 県域支店CDを設定
                rec.setEigyoCd(rsWrap.getInt("A_EIGYO_CD"));
                // サービスセンタCDを設定
                rec.setScCd(rsWrap.getInt("A_SC_CD"));
                // ビルIDを設定
                rec.setBillId(rsWrap.getString("A_BILL_ID"));
                // 設置フロアCDを設定
                rec.setFloorCd(rsWrap.getInt("A_FLOOR_CD"));
                // 資産管理会社CDを設定
                rec.setSisnkaiCd(rsWrap.getInt("A_SISNKAI_CD"));
                // 資産管理事務所CDを設定
                rec.setSisnjgshCd(rsWrap.getInt("A_SISNJGSH_CD"));
                // 資産管理事業本部CDを設定
                rec.setSisnjghbCd(rsWrap.getIntNull("A_SISNJGHB_CD"));
                // 資産管理事業部CDを設定
                rec.setSisnjgbuCd(rsWrap.getIntNull("A_SISNJGBU_CD"));
                // 新設中試験モードフラグを設定
                rec.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));
                // 運用開始日時を設定
                rec.setUnyoFromDt(rsWrap.getString("A_UNYO_FROM_DT"));
                // 設置フロア名称を設定
                rec.setFloorNm(rsWrap.getString("A_FLOOR_NM"));
                // ビル履歴IDを設定
                rec.setBillRid(rsWrap.getLong("A_BILL_RID"));
                // 資産管理会社履歴ID（ビル）を設定
                rec.setSisnkaiBkRid(rsWrap.getLongNull("A_SISNKAI_BK_RID"));
                // 資産管理会社履歴ID（装置）を設定
                rec.setSisnkaiSoRid(rsWrap.getLong("A_SISNKAI_SO_RID"));

                list.add(rec);
            }
        }
        return list;
    }

}
/*
 * $Log: MonitorEquipSpecifyDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */