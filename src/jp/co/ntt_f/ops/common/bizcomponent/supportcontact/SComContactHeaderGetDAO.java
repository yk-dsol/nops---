package jp.co.ntt_f.ops.common.bizcomponent.supportcontact;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応連絡先一覧のヘッダ情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class SComContactHeaderGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComContactHeaderGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SComContactHeaderGetDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ビルランク（一般）です。
     */
    private static final int BLRANK_NORMAL = 2;

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SComContactHeaderGetDAO");

    /**
     * レコードを格納するＭＡＰです。
     */
    private HashMap record  = null;

    /**
     * レスポンスＢＯです。
     */
    private SComContactHeaderGetResBO req = null;

    /**
     * ＤＢコネクションです。
     */
    private DBConnection conn = null;

    /**
     * プリペアードステートメントです。
     */
    private PreparedStatement pstmt = null;

    /**
     * リザルトセットです。
     */
    private ResultSet rs = null;

    /**
     * 対応基本IDカウント用SQL 文です。
     */
    private static final String TAIOU_SQL = "SELECT COUNT(*) "
        + HINT + " FROM E_TAIOU T WHERE ? = T.A_TAIOU_ID";

    /**
     * SQL 文です。
     */
    private static final String SQL = "SELECT "
    + HINT
    +     " T.A_TAIOU_NO,"
    +     " T.A_SITEN_CD,"
    +     " T.A_SITEN_RID,"
    +     " T.A_EIGYO_CD,"
    +     " T.A_EIGYO_RID,"
    +     " T.A_SC_CD,"
    +     " T.A_SC_RID,"
    +     " T.A_BILL_ID,"
    +     " T.A_BILL_RID,"
    +     " T.A_BILL_TA_NM,"
    +     " T.A_FLOOR_CD,"
    +     " T.A_FLOOR_TA_NM,"
    +     " T.A_GOKI,"
    +     " T.A_TAIOU_SOT_NM,"
    +     " T.A_SOT_NM2,"
    +     " T.A_SISNKAI_BK_RID,"
    +     " T.A_SOTI_ID,"
    +     " T.A_KSOUCHI_RID,"
    +     " T.A_SISNKAI_SOTA_CD,"
    +     " T.A_SISNKAI_SO_RID,"
    +     " T.A_SISNKAI_TA_NM,"

    +     " T.A_SISNJGSH_RID,"
    +     " T.A_SISNJGSH_CD,"
    +     " T.A_SISNJGSH_NM,"

    +     " B.A_SITEN_NM,"
    +     " B.A_SITEN_RID As A_SITEN_RID_EX,"

    +     " E.A_EIGYO_NM,"
    +     " E.A_EIGYO_RID As A_EIGYO_RID_EX,"

    +     " S.A_SC_NM,"
    +     " S.A_SC_RID As A_SC_RID_EX,"

    +     " I.A_BILL_KNM,"
    +     " I.A_BILL_RID As A_BILL_RID_EX,"
    +     " I.A_BLRANK_CD,"

    +     " BR.A_BLRANK_CD As A_BLRANK_CD_EX,"
    +     " BR.A_BLRANK_NM,"

    +     " K.A_SISNKAI_NM,"
    +     " K.A_SISNKAI_CD,"
    +     " K.A_SISNKAI_RID As A_SISNKAI_BK_RID_EX,"

    +     " T.A_REN_END_CD,"
    +     " T.A_TAIOU_SOTISBT_CD,"
    
    +     " F.A_FLOOR_NM"

    + " FROM"
    +     " E_TAIOU T,"
    +     " E_SITEN B,"
    +     " E_EIGYO E,"
    +     " E_SC S,"
    +     " E_KIKIBILL I,"
    +     "(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
    +     " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "'"
    +     " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) BR,"
    +     " E_SISNKAI K,"
    +     " E_STFOOR F"
    + " WHERE"
    +     " ? = T.A_TAIOU_ID"
    +     " AND T.A_SITEN_RID = B.A_SITEN_RID(+)"
    +     " AND T.A_EIGYO_RID = E.A_EIGYO_RID(+)"
    +     " AND T.A_SC_RID = S.A_SC_RID(+)"
    +     " AND T.A_SISNKAI_BK_RID = K.A_SISNKAI_RID(+)"
    +     " AND T.A_BILL_RID = I.A_BILL_RID(+)"
    +     " AND T.A_FLOOR_CD = F.A_FLOOR_CD(+) "
    +     " AND I.A_BLRANK_CD = BR.A_BLRANK_CD(+) ";

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dbConn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection dbConn, IBusinessObject bo) throws SQLException {

        ArrayList lst = new ArrayList();

        //リクエストを取得
        req = (SComContactHeaderGetResBO)bo;

        //コネクションの受け渡し
        conn = dbConn;

        try {
            record = new HashMap();
            //対応基本IDでの検索結果が０件の場合、対象項目に？を設定します。
            if (selectTaiou()) {
                //リストに検索結果を1件追加します。
                lst.add(record);
            } else {
                //全ての項目に検索結果を設定します。
                selectAll();
                lst.add(record);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
        return lst;
    }

    /**
     * <p>[概 要] 対応基本IDでの検索結果が０件の場合、対象項目に？を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    private boolean selectTaiou() throws SQLException {

        pstmt = conn.prepareStatement(TAIOU_SQL);
        //select条件句を設定します。
        pstmt.setLong(1, Long.parseLong(req.getTaiouId()));

        //検索を実行
        rs = pstmt.executeQuery();

        //検索結果をBOに格納
        if (rs.next()) {
            //検索結果が０件の場合、対象項目に？を設定します。
            if (rs.getInt(1) == 0) {
                record.put(SComContactHeaderGetResBO.TAIOU_NO, null);
                record.put(SComContactHeaderGetResBO.A_SITEN_RID, null);
                record.put(SComContactHeaderGetResBO.SITEN_NM, "");
                record.put(SComContactHeaderGetResBO.A_EIGYO_RID, null);
                record.put(SComContactHeaderGetResBO.EIGYO_NM, "");
                record.put(SComContactHeaderGetResBO.A_SC_RID, null);
                record.put(SComContactHeaderGetResBO.SC_NM, "");
                record.put(SComContactHeaderGetResBO.A_BILL_RID, null);
                record.put(SComContactHeaderGetResBO.BILL_TA_NM, "");
                record.put(SComContactHeaderGetResBO.BILL_ID, null);
                record.put(SComContactHeaderGetResBO.BILL_KNM, null);
                record.put(SComContactHeaderGetResBO.A_FLOOR_CD, null);
                record.put(SComContactHeaderGetResBO.A_FLOOR_NM, "");
                record.put(SComContactHeaderGetResBO.FLOOR_TA_NM, "");               
                record.put(SComContactHeaderGetResBO.A_KSOUCHI_RID, null);
                record.put(SComContactHeaderGetResBO.A_SOTI_ID, null);              
                record.put(SComContactHeaderGetResBO.TAIOU_SOTISBT_CD, null);
                record.put(SComContactHeaderGetResBO.TAIOU_SOT_NM, "");
                record.put(SComContactHeaderGetResBO.SOT_NM2, null);
                record.put(SComContactHeaderGetResBO.GOKI, null);
                record.put(SComContactHeaderGetResBO.SISNKAI_NM, "");
                record.put(SComContactHeaderGetResBO.A_SISNKAI_BK_RID, null);
                record.put(SComContactHeaderGetResBO.SISNKAI_CD, null);
                record.put(SComContactHeaderGetResBO.SISNKAI_SO_RID, null);
                record.put(SComContactHeaderGetResBO.SISNKAI_SO_NM, "");
                record.put(SComContactHeaderGetResBO.REN_END_CD, null);
                record.put(SComContactHeaderGetResBO.SISNJGSH_NM, "");
                record.put(SComContactHeaderGetResBO.A_SISNJGSH_RID, null);
                record.put(SComContactHeaderGetResBO.A_SISNJGSH_CD, null);
                return true;
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 対応ＩＤで検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectAll() throws SQLException {

        pstmt = conn.prepareStatement(SQL);
        //select条件句を設定します。
        pstmt.setLong(1, Long.parseLong(req.getTaiouId()));

        //検索を実行
        rs = pstmt.executeQuery();
        ResultSetWrap wrap = new ResultSetWrap(rs);

        //検索結果をBOに格納
        if (rs.next()) {
            record = new HashMap();
            // 対応NO
            record.put(SComContactHeaderGetResBO.TAIOU_NO, wrap.getString("A_TAIOU_NO"));
            
            //ブロック支店履歴ID
            record.put(SComContactHeaderGetResBO.A_SITEN_RID,
                wrap.getString(SComContactHeaderGetResBO.A_SITEN_RID));

            // 支店名称
            String wkStr = wrap.getString("A_SITEN_NM");
            if (wkStr == null) {
                if (wrap.getString("A_SITEN_RID") != null && wrap.getString("A_SITEN_RID_EX") == null) {
                    wkStr = "？？？？？";
                } else  {
                    wkStr = "－";
                }
            }
            record.put(SComContactHeaderGetResBO.SITEN_NM, wkStr);
            
            //県域支店履歴ID
            record.put(SComContactHeaderGetResBO.A_EIGYO_RID,
                wrap.getString(SComContactHeaderGetResBO.A_EIGYO_RID));

            // 県域名称
            wkStr = wrap.getString("A_EIGYO_NM");
            if (wkStr == null) {
                if (wrap.getString("A_EIGYO_RID") != null && wrap.getString("A_EIGYO_RID_EX") == null) {
                    wkStr = "？？？？？";
                } else  {
                    wkStr = "－";
                }
            }
            record.put(SComContactHeaderGetResBO.EIGYO_NM, wkStr);
            
            //サービスセンタ履歴ID
            record.put(SComContactHeaderGetResBO.A_SC_RID,
                wrap.getString(SComContactHeaderGetResBO.A_SC_RID));

            // サービスセンタ名称
            wkStr = wrap.getString("A_SC_NM");
            if (wkStr == null) {
                if (wrap.getString("A_SC_RID") != null && wrap.getString("A_SC_RID_EX") == null) {
                    wkStr = "？？？？？？？？？？";
                } else  {
                    wkStr = "－";
                }
            }
            record.put(SComContactHeaderGetResBO.SC_NM, wkStr);
            
            //ビル履歴ID
            record.put(SComContactHeaderGetResBO.A_BILL_RID,
                wrap.getString(SComContactHeaderGetResBO.A_BILL_RID));

            // ビル名称
            wkStr = wrap.getString("A_BILL_TA_NM");
            if (wkStr == null) {
                wkStr = "－";
            }
            int intBilRankCd = wrap.getIntNull("A_BLRANK_CD");    // ビルランク
            String strBillRankNm = wrap.getString("A_BLRANK_NM");
            if (strBillRankNm == null) {
                if (wrap.getString("A_BLRANK_CD") != null && wrap.getString("A_BLRANK_CD_EX") == null) {
                    strBillRankNm = "？";
                } else  {
                    strBillRankNm = "";
                }
            } else if (intBilRankCd != BLRANK_NORMAL) {
                if (wrap.getString("A_BILL_TA_NM") != null) {
                    wkStr = strBillRankNm + wkStr;
                }
            }
            record.put(SComContactHeaderGetResBO.BILL_TA_NM, wkStr);
            
            //ビルID
            record.put(SComContactHeaderGetResBO.BILL_ID, wrap.getString("A_BILL_ID"));

            // ビル読み仮名
            wkStr = wrap.getString("A_BILL_KNM");
            if (wrap.getString("A_BILL_TA_NM") != null) {
                if (wkStr == null) {
                    if (wrap.getString("A_BILL_RID") != null && wrap.getString("A_BILL_RID_EX") == null) {
                        wkStr = "？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？";
                    } else  {
                        wkStr = "－";
                    }
                }
            }
            record.put(SComContactHeaderGetResBO.BILL_KNM, wkStr);

            // フロアコード
            record.put(SComContactHeaderGetResBO.A_FLOOR_CD,
                wrap.getString(SComContactHeaderGetResBO.A_FLOOR_CD));
            
            //フロア名称
            wkStr = wrap.getString(SComContactHeaderGetResBO.A_FLOOR_NM);
            if (wkStr == null) {
                wkStr = "－";
            }
            record.put(SComContactHeaderGetResBO.A_FLOOR_NM, wkStr);
            
            // フロア名称(混在)
            wkStr = wrap.getString("A_FLOOR_TA_NM");
            if (wkStr == null) {
                wkStr = "－";
            }
            record.put(SComContactHeaderGetResBO.FLOOR_TA_NM, wkStr);
            
            //監視装置履歴ID
            record.put(SComContactHeaderGetResBO.A_KSOUCHI_RID,
                wrap.getString(SComContactHeaderGetResBO.A_KSOUCHI_RID));
            
            //監視装置ID
            record.put(SComContactHeaderGetResBO.A_SOTI_ID,
                wrap.getString(SComContactHeaderGetResBO.A_SOTI_ID));

            // 対応装置種別ＣＤ
            record.put(SComContactHeaderGetResBO.TAIOU_SOTISBT_CD, wrap.getString("A_TAIOU_SOTISBT_CD"));

            // 対応装置名称
            wkStr = wrap.getString("A_TAIOU_SOT_NM");
            if (wkStr == null) {
                wkStr = "－";
            }
            record.put(SComContactHeaderGetResBO.TAIOU_SOT_NM, wkStr);

            // 監視装置名称（個別）
            wkStr = wrap.getString("A_SOT_NM2");
            if (wkStr == null) {
                wkStr = "";
            }
            record.put(SComContactHeaderGetResBO.SOT_NM2, wkStr);

            // 号器
            record.put(SComContactHeaderGetResBO.GOKI, wrap.getString("A_GOKI"));

            // 資産管理会社名称（ビル）
            wkStr = wrap.getString("A_SISNKAI_NM");
            if (wkStr == null) {
                if (wrap.getString("A_SISNKAI_BK_RID") != null && wrap.getString("A_SISNKAI_BK_RID_EX") == null) {
                    wkStr = "？？？？？？？？？？？？？？？？？？？？";
                } else  {
                    wkStr = "－";
                }
            }
            record.put(SComContactHeaderGetResBO.SISNKAI_NM, wkStr);

            // 資産管理会社履歴ＩＤ（ビル）
            record.put(SComContactHeaderGetResBO.A_SISNKAI_BK_RID,
                wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_BK_RID));
            
//            // 資産管理会社ＣＤ（ビル）
//            //キーがA_SISNKAI_SO_CDとしてMapにPutされている。→間違いでは？2006/02/07修正
//            record.put(SComContactHeaderGetResBO.SISNKAI_CD, wrap.getString("A_SISNKAI_CD"));

            
            // 資産管理会社ＣＤ（ビル）
            record.put(SComContactHeaderGetResBO.A_SISNKAI_CD,
                wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_CD));

            // 資産管理会社履歴ＩＤ（設備）
            //キーがSISNKAI_SO_RIDとしてMapにPutされている。他のDAOクラスとの共通化のため、
            //下にキーをA_SISNKAI_SO_RIDとしてPutする一文を追加する。
            //キーSISNKAI_SO_RIDで取得しているメソッドがあると困るため、そちらも残したままにしておく。
            record.put(SComContactHeaderGetResBO.SISNKAI_SO_RID, wrap.getString("A_SISNKAI_SO_RID"));
            record.put(SComContactHeaderGetResBO.A_SISNKAI_SO_RID,
                wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_SO_RID));

            // 資産管理会社CD（設備）
            //取得したカラム名はA_SISNKAI_SOTA_CDですが、他のDAOクラスとの共通化のため、
            //(SComContactHeaderGet2DAOクラス・ItemNameGetDAOクラスでの取得)
            //A_SISNKAI_SO_CDをキーとしてPUTします。
            record.put(SComContactHeaderGetResBO.A_SISNKAI_SO_CD,
                wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_SOTA_CD));

            // 資産管理会社名称（設備）
            wkStr = wrap.getString("A_SISNKAI_TA_NM");
            if (wkStr == null) {
                wkStr = "－";
            }
            record.put(SComContactHeaderGetResBO.SISNKAI_SO_NM, wkStr);
            
            //終報連絡状態CD
            record.put(SComContactHeaderGetResBO.REN_END_CD, wrap.getString("A_REN_END_CD"));

            // 資産管理事業所名称
            wkStr = wrap.getString("A_SISNJGSH_NM");
            if (wkStr == null) {
                wkStr = "－";
            }
            record.put(SComContactHeaderGetResBO.SISNJGSH_NM, wkStr);
            
            //資産管理事業所履歴ID
            record.put(SComContactHeaderGetResBO.A_SISNJGSH_RID,
                wrap.getString(SComContactHeaderGetResBO.A_SISNJGSH_RID));
            
            //資産管理事業所CD
            record.put(SComContactHeaderGetResBO.A_SISNJGSH_CD,
                wrap.getString(SComContactHeaderGetResBO.A_SISNJGSH_CD));
        }
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}
/*
 * $Log: SComContactHeaderGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */