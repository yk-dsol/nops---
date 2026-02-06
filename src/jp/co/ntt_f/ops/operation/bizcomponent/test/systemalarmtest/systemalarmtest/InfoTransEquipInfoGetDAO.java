package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// v3_1-56 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// v3_1-56 追加行
import jp.co.ntt_f.ops.common.constants.LinkFlgConstants;
// v3_1-56 削除行
//import jp.co.ntt_f.ops.common.constants.OBLineFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
// v3_1-56 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 情報転送装置情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56,v3_2-365 変更</p>
 * <p>[履 歴] 2008/02/15 CW31-0187 SI 修正</p>
 * <p>[履 歴] 2008/02/25 CW31-0257 PT 対応</p>
 * <p>[履 歴] 2012/09/10 CWII-1575 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/11/08 原口 雅則 v3_1-56,v3_2-365 変更
 * @author 2008/02/15 原口 雅則 CW31-0187 SI 修正
 * @author 2008/02/25 原口 雅則 CW31-0257 PT 修正
 * @author 2012/09/10 尹 喜眞 CWII-1575 SIバグ修正
 */
public class InfoTransEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置情報取得";

    /**
     * ヒント句です。
     */
    // v3_1-56,v3_2-365 変更開始
    //private static final String HINT = DBUtil.createSelHint("",
    //                "InfoTransEquipInfoGetDAO");
    // CWII-1575 SI 変更開始
    // private static final String HINT = DBUtil.createSelHint("LEADING(B)"
    //        + " INDEX(A E_XFER_N3)"
    //        + " INDEX(B E_KIKIBILL_N1)"
    //        + " INDEX(C E_MULTIPURP_CODE_N1)"
    //        + " INDEX(D E_SISNKAI_N1)"
    //        + " INDEX(E E_STFOOR_P)"
    //        + " INDEX(F E_SISNKAI_N1)"
    //        + " INDEX(G E_SISNJGSH_N1)"
    //        + " INDEX(H E_KANNI_SYUU_N2)"
    //        + " INDEX(I E_MULTIPURP_CODE_N1)"
    //        // CW31-0187 SI 修正開始
    //        //+ " INDEX(J E_TOKUI_N6)"
    //        + " INDEX(J E_TOKUI_N3)"
    //        // CW31-0187 SI 修正終了
    //        + " INDEX(K E_TOKUI_N2)"
    //        + " INDEX(L E_TOKUI_N1)"
    //        + " INDEX(M E_TOKUI_N5)"
    //        + " INDEX(N E_TOKUI_N5)"
    //        + " USE_NL(A C D E F G H I J K L M N)", "InfoTransEquipInfoGetDAO");
    private static final String HINT = DBUtil.createSelHint("", "InfoTransEquipInfoGetDAO");
    // CWII-1575 SI 変更終了
    // v3_1-56,v3_2-365 変更終了

    // v3_1-56 削除開始
    ///**
    // * メッセージ出力変数です。
    // */
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil
    //                .getMessageHandlingHelper(InfoTransEquipInfoGetDAO.class);
    // v3_1-56 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public InfoTransEquipInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        InfoTransEquipInfoSrchReqBO paramBO = (InfoTransEquipInfoSrchReqBO) bo;
        StringBuffer sb = new StringBuffer();
        // v3_1-56,v3_2-365 変更開始
        //sb.append("SELECT ");
        //sb.append(HINT);
        //sb.append(" A.A_XFER_ID AS XFER_ID");
        //sb.append(" ,A.A_XFER_RID AS XFER_RID");
        //sb.append(" ,B.A_BILL_ID AS BILL_ID");
        //sb.append(" ,B.A_BILL_RID AS BILL_RID");
        //sb.append(" ,B.A_BILL_NM AS BILL_NM");
        //sb.append(" ,DECODE(B.A_BILL_KNM , NULL , '－' , B.A_BILL_KNM) AS BILL_KNM");
        //sb.append(" ,B.A_BILL_KNM AS ORDER_BILL_KNM");
        //sb.append(" ,B.A_BLRANK_CD AS BLRANK_CD");
        //sb.append(" ,E.A_CODE_PROP_NM AS CODE_PROP_NM");
        //sb.append(" ,B.A_SISNKAI_CD AS SISNKAI_CD");
        //sb.append(" ,D.A_SISNKAI_RID AS SISNKAI_RID");
        //sb.append(" ,DECODE(D.A_SISNKAI_NM , NULL , '？？？？？？？？？？？？？？？？？？？？' , D.A_SISNKAI_NM) AS SISNKAI_NM");
        //sb.append(" ,A.A_FLOOR_CD AS FLOOR_CD");
        //sb.append(" ,DECODE(C.A_FLOOR_NM , NULL , '？？？？？' , C.A_FLOOR_NM) AS FLOOR_NM");
        //sb.append(" ,A.A_KIKI_CD AS KIKI_CD");
        //sb.append(" ,A.A_XFER_CNM AS XFER_CNM");
        //sb.append(" ,DECODE(A.A_XFER_KNM , NULL , '－' , A.A_XFER_KNM) AS XFER_KNM");
        //sb.append(" ,A.A_GOKI AS GOKI");
        //sb.append(" ,A.A_SISNKAI_CD AS SISNKAI_SO_CD");
        //sb.append(" ,F.A_SISNKAI_RID AS SISNKAI_SO_RID");
        //sb.append(" ,A.A_SISNJGSH_CD AS SISNJGSH_CD");
        //sb.append(" ,G.A_SISNJGSH_RID AS SISNJGSH_RID");
        //
        //sb.append(" FROM E_XFER A");
        //sb.append(" ,E_KIKIBILL B");
        //sb.append(" ,E_STFOOR C");
        //sb.append(" ,E_SISNKAI D");
        //sb.append(" ,E_MULTIPURP_CODE E");
        //sb.append(" ,E_SISNKAI F");
        //sb.append(" ,E_SISNJGSH G");
        //
        //sb.append(" WHERE");
        //
        //if (paramBO.getBillId() != null) {
        //    sb.append(" A.A_BILL_ID = ?");
        //} else {
        //    sb.append(" A.A_BILL_ID IN (");
        //    sb.append(" SELECT H.A_BILL_ID");
        //    sb.append(" FROM E_KIKIBILL H");
        //    sb.append(" WHERE H.A_SITEN_CD = ? AND H.A_EIGYO_CD = ? AND H.A_SC_CD = ? AND H.A_GENYOU_FLG = ");
        //    sb.append(GenyouFlgConstants.FLAG_ON);
        //    sb.append(")");
        //}
        //
        //sb.append(" AND A.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND A.A_RESBT_CD IN");
        //sb.append(" (");
        //sb.append(" SELECT I.A_CODE_PROP FROM E_MULTIPURP_CODE I WHERE I.A_MULTCODE_ID = '");
        //sb.append(MultipurpCodeManager.TEST_TARGET_RE_SBT);
        //sb.append("'");
        //sb.append(" AND I.A_YUKO_FROM_DT <= SYSDATE AND I.A_YUKO_END_DT > SYSDATE");
        //sb.append(" )");
        //sb.append(" AND A.A_OBLINE_FLG = ");
        //sb.append(OBLineFlgConstants.FLAG_ON);
        //sb.append(" AND B.A_BILL_ID = A.A_BILL_ID");
        //sb.append(" AND B.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND C.A_FLOOR_CD(+) = A.A_FLOOR_CD");
        //sb.append(" AND D.A_SISNKAI_CD(+) = B.A_SISNKAI_CD");
        //sb.append(" AND D.A_GENYOU_FLG(+) = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND E.A_MULTCODE_ID(+) = '");
        //sb.append(MultipurpCodeManager.BILL_RANK);
        //sb.append("'");
        //sb.append(" AND E.A_CODE_PROP(+) = B.A_BLRANK_CD");
        //sb.append(" AND E.A_YUKO_FROM_DT(+) <= SYSDATE");
        //sb.append(" AND E.A_YUKO_END_DT(+) > SYSDATE");
        //sb.append(" AND F.A_SISNKAI_CD = A.A_SISNKAI_CD");
        //sb.append(" AND F.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND G.A_SISNJGSH_CD = A.A_SISNJGSH_CD");
        //sb.append(" AND G.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //
        //sb.append(" UNION");
        //
        //sb.append(" SELECT ");
        //sb.append(" A.A_XFER_ID AS XFER_ID");
        //sb.append(" ,A.A_XFER_RID AS XFER_RID");
        //sb.append(" ,C.A_BILL_ID AS BILL_ID");
        //sb.append(" ,C.A_BILL_RID AS BILL_RID");
        //sb.append(" ,C.A_BILL_NM AS BILL_NM");
        //sb.append(" ,DECODE(C.A_BILL_KNM , NULL , '－' , C.A_BILL_KNM) AS BILL_KNM");
        //sb.append(" ,C.A_BILL_KNM AS ORDER_BILL_KNM");
        //sb.append(" ,C.A_BLRANK_CD AS BLRANK_CD");
        //sb.append(" ,F.A_CODE_PROP_NM AS CODE_PROP_NM");
        //sb.append(" ,C.A_SISNKAI_CD AS SISNKAI_CD");
        //sb.append(" ,E.A_SISNKAI_RID AS SISNKAI_RID");
        //sb.append(" ,DECODE(E.A_SISNKAI_NM , NULL , '？？？？？？？？？？？？？？？？？？？？' , E.A_SISNKAI_NM) AS SISNKAI_NM");
        //sb.append(" ,A.A_FLOOR_CD AS FLOOR_CD");
        //sb.append(" ,DECODE(D.A_FLOOR_NM , NULL , '？？？？？' , D.A_FLOOR_NM) AS FLOOR_NM");
        //sb.append(" ,A.A_KIKI_CD AS KIKI_CD");
        //sb.append(" ,A.A_XFER_CNM AS XFER_CNM");
        //sb.append(" ,DECODE(A.A_XFER_KNM , NULL , '－' , A.A_XFER_KNM) AS XFER_KNM");
        //sb.append(" ,A.A_GOKI AS GOKI");
        //sb.append(" ,A.A_SISNKAI_CD AS SISNKAI_SO_CD");
        //sb.append(" ,G.A_SISNKAI_RID AS SISNKAI_SO_RID");
        //sb.append(" ,A.A_SISNJGSH_CD AS SISNJGSH_CD");
        //sb.append(" ,H.A_SISNJGSH_RID AS SISNJGSH_RID");
        //
        //sb.append(" FROM E_XFER A");
        //sb.append(" ,E_KANNI_SYUU B");
        //sb.append(" ,E_KIKIBILL C");
        //sb.append(" ,E_STFOOR D");
        //sb.append(" ,E_SISNKAI E");
        //sb.append(" ,E_MULTIPURP_CODE F");
        //sb.append(" ,E_SISNKAI G");
        //sb.append(" ,E_SISNJGSH H");
        //
        //sb.append(" WHERE");
        //
        //if (paramBO.getBillId() != null) {
        //    sb.append(" A.A_BILL_ID = ?");
        //} else {
        //    sb.append(" A.A_BILL_ID IN (");
        //    sb.append(" SELECT I.A_BILL_ID");
        //    sb.append(" FROM E_KIKIBILL I");
        //    sb.append(" WHERE I.A_SITEN_CD = ? AND I.A_EIGYO_CD = ? AND I.A_SC_CD = ? AND I.A_GENYOU_FLG = ");
        //    sb.append(GenyouFlgConstants.FLAG_ON);
        //    sb.append(")");
        //}
        //
        //sb.append(" AND A.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND A.A_RESBT_CD IN");
        //sb.append(" (");
        //sb.append(" SELECT J.A_CODE_PROP FROM E_MULTIPURP_CODE J WHERE J.A_MULTCODE_ID = '");
        //sb.append(MultipurpCodeManager.TEST_TARGET_RE_SBT);
        //sb.append("'");
        //sb.append(" AND J.A_YUKO_FROM_DT <= SYSDATE AND J.A_YUKO_END_DT > SYSDATE");
        //sb.append(" )");
        //sb.append(" AND A.A_OBLINE_FLG = ");
        //sb.append(OBLineFlgConstants.FLAG_OFF);
        //sb.append(" AND B.A_XFER_ID = A.A_XFER_ID");
        //sb.append(" AND C.A_BILL_ID = A.A_BILL_ID");
        //sb.append(" AND C.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND D.A_FLOOR_CD(+) = A.A_FLOOR_CD");
        //sb.append(" AND E.A_SISNKAI_CD(+) = C.A_SISNKAI_CD");
        //sb.append(" AND E.A_GENYOU_FLG(+) = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND F.A_MULTCODE_ID(+) = '");
        //sb.append(MultipurpCodeManager.BILL_RANK);
        //sb.append("'");
        //sb.append(" AND F.A_CODE_PROP(+) = C.A_BLRANK_CD");
        //sb.append(" AND F.A_YUKO_FROM_DT(+) <= SYSDATE");
        //sb.append(" AND F.A_YUKO_END_DT(+) > SYSDATE");
        //sb.append(" AND G.A_SISNKAI_CD = A.A_SISNKAI_CD");
        //sb.append(" AND G.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);
        //sb.append(" AND H.A_SISNJGSH_CD = A.A_SISNJGSH_CD");
        //sb.append(" AND H.A_GENYOU_FLG = ");
        //sb.append(GenyouFlgConstants.FLAG_ON);

        sb.append("SELECT ");
        sb.append(HINT);
        // CW31-0257 PT 追加行
        sb.append(" DISTINCT");
        sb.append(" A.A_XFER_ID AS XFER_ID");
        sb.append(", A.A_XFER_RID AS XFER_RID");
        sb.append(", B.A_BILL_ID AS BILL_ID");
        sb.append(", B.A_BILL_RID AS BILL_RID");
        sb.append(", B.A_BILL_NM AS BILL_NM");
        sb.append(", B.A_BILL_KNM AS ORDER_BILL_KNM");
        sb.append(", DECODE(B.A_BILL_KNM , NULL , '－' , B.A_BILL_KNM) AS BILL_KNM");
        sb.append(", B.A_BLRANK_CD AS BLRANK_CD");
        sb.append(", C.A_CODE_PROP_NM AS BLRANK_NM");
        sb.append(", B.A_SISNKAI_CD AS SISNKAI_CD");
        sb.append(", D.A_SISNKAI_RID AS SISNKAI_RID");
        sb.append(", DECODE(D.A_SISNKAI_NM , NULL , '？？？？？？？？？？？？？？？？？？？？', D.A_SISNKAI_NM) AS SISNKAI_NM");
        sb.append(", A.A_FLOOR_CD AS FLOOR_CD");
        sb.append(", DECODE(E.A_FLOOR_NM , NULL , '？？？？？' , E.A_FLOOR_NM) AS FLOOR_NM");
        sb.append(", A.A_KIKI_CD AS KIKI_CD");
        sb.append(", A.A_XFER_CNM AS XFER_CNM");
        sb.append(", DECODE(A.A_XFER_KNM , NULL , '－' , A.A_XFER_KNM) AS XFER_KNM");
        sb.append(", A.A_GOKI AS GOKI");
        sb.append(", A.A_SISNKAI_CD AS SISNKAI_SO_CD");
        sb.append(", F.A_SISNKAI_RID AS SISNKAI_SO_RID");
        sb.append(", A.A_SISNJGSH_CD AS SISNJGSH_CD");
        sb.append(", G.A_SISNJGSH_RID AS SISNJGSH_RID");
        sb.append(", H.A_KANNIRE_ID AS KANNIRE_ID");
        sb.append(", A.A_OBLINE_FLG AS OBLINE_FLG");
        sb.append(", I.A_CODE_PROP AS RESBT_CD");
        // CW31-0257 PT 修正開始
        //sb.append(", J.A_TOKUI_ID AS TOKUI_ID_EIGYO");
        //sb.append(", K.A_TOKUI_ID AS TOKUI_ID_SC");
        //sb.append(", L.A_TOKUI_ID AS TOKUI_ID_BILL");
        //sb.append(", M.A_TOKUI_ID AS TOKUI_ID_XFER");
        //sb.append(", N.A_TOKUI_ID AS TOKUI_ID_SIRU");
        sb.append(", CASE WHEN J.A_TOKUI_ID IS NOT NULL THEN 1 ELSE J.A_TOKUI_ID END TOKUI_ID_EIGYO");
        sb.append(", CASE WHEN K.A_TOKUI_ID IS NOT NULL THEN 1 ELSE K.A_TOKUI_ID END TOKUI_ID_SC");
        sb.append(", CASE WHEN L.A_TOKUI_ID IS NOT NULL THEN 1 ELSE L.A_TOKUI_ID END TOKUI_ID_BILL");
        sb.append(", CASE WHEN M.A_TOKUI_ID IS NOT NULL THEN 1 ELSE M.A_TOKUI_ID END TOKUI_ID_XFER");
        sb.append(", CASE WHEN N.A_TOKUI_ID IS NOT NULL THEN 1 ELSE N.A_TOKUI_ID END TOKUI_ID_SIRU");
        // CW31-0257 PT 修正終了
        sb.append(" FROM E_XFER A");
        sb.append(", E_KIKIBILL B");
        sb.append(", E_MULTIPURP_CODE C");
        sb.append(", E_SISNKAI D");
        sb.append(", E_STFOOR E");
        sb.append(", E_SISNKAI F");
        sb.append(", E_SISNJGSH G");
        sb.append(", E_KANNI_SYUU H");
        sb.append(", E_MULTIPURP_CODE I");
        sb.append(", E_TOKUI J");
        sb.append(", E_TOKUI K");
        sb.append(", E_TOKUI L");
        sb.append(", E_TOKUI M");
        sb.append(", E_TOKUI N");

        sb.append(" WHERE");

        if (paramBO.getBillId() != null) {
            sb.append(" A.A_BILL_ID = ?");
        } else {
            sb.append(" A.A_BILL_ID IN (");
            sb.append(" SELECT /*+ INDEX(O E_KIKIBILL_N9) */ O.A_BILL_ID");
            sb.append(" FROM E_KIKIBILL O");
            sb.append(" WHERE O.A_SITEN_CD = ?");
            sb.append(" AND O.A_EIGYO_CD = ?");
            sb.append(" AND O.A_SC_CD = ?");
            sb.append(" AND O.A_GENYOU_FLG = ");
            sb.append(GenyouFlgConstants.FLAG_ON);
            sb.append(")");
        }

        sb.append(" AND A.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND H.A_XFER_ID (+) = A.A_XFER_ID");
        sb.append(" AND B.A_BILL_ID = A.A_BILL_ID");
        sb.append(" AND B.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND E.A_FLOOR_CD (+) = A.A_FLOOR_CD");
        sb.append(" AND D.A_SISNKAI_CD (+) = B.A_SISNKAI_CD");
        sb.append(" AND D.A_GENYOU_FLG (+) = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND C.A_MULTCODE_ID (+) = '");
        sb.append(MultipurpCodeManager.BILL_RANK);
        sb.append("'");
        sb.append(" AND C.A_CODE_PROP (+) = B.A_BLRANK_CD");
        sb.append(" AND C.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND C.A_YUKO_END_DT(+) > SYSDATE");
        sb.append(" AND F.A_SISNKAI_CD = A.A_SISNKAI_CD");
        sb.append(" AND F.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND G.A_SISNJGSH_CD = A.A_SISNJGSH_CD");
        sb.append(" AND G.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND I.A_MULTCODE_ID (+) = '");
        sb.append(MultipurpCodeManager.TEST_TARGET_RE_SBT);
        sb.append("'");
        sb.append(" AND I.A_CODE_PROP (+) = A.A_RESBT_CD");
        sb.append(" AND I.A_YUKO_FROM_DT (+) <= SYSDATE");
        sb.append(" AND I.A_YUKO_END_DT (+) > SYSDATE");
        sb.append(" AND J.A_EIGYO_CD (+) = B.A_EIGYO_CD");
        sb.append(" AND J.A_LINK_FLG (+) = ");
        sb.append(LinkFlgConstants.LINK_EIGYO);
        sb.append(" AND K.A_SC_CD (+) = B.A_SC_CD");
        sb.append(" AND K.A_LINK_FLG (+) = ");
        sb.append(LinkFlgConstants.LINK_SC);
        sb.append(" AND L.A_BILL_ID (+) = A.A_BILL_ID");
        sb.append(" AND L.A_LINK_FLG (+) = ");
        sb.append(LinkFlgConstants.LINK_BILL);
        sb.append(" AND M.A_SOTI_ID (+) = A.A_XFER_ID");
        sb.append(" AND M.A_LINK_FLG (+) = ");
        sb.append(LinkFlgConstants.LINK_SOTI);
        sb.append(" AND N.A_SOTI_ID (+) = H.A_KANNIRE_ID");
        sb.append(" AND N.A_LINK_FLG (+) = ");
        sb.append(LinkFlgConstants.LINK_SOTI);
        // v3_1-56,v3_2-365 変更終了

        sb.append(" ORDER BY ORDER_BILL_KNM, FLOOR_CD, KIKI_CD, GOKI");

        return sb.toString();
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
            ResultSetWrap resultSetWrap = new ResultSetWrap(rs);

            while (rs.next()) {

                InfoTransEquipInfoBO rec = new InfoTransEquipInfoBO();

                // 情報転送装置ＩＤを設定
                rec.setXferId(resultSetWrap.getString("XFER_ID"));

                // 情報転送装置履歴ＩＤを設定
                rec.setXferRid(resultSetWrap.getLongNull("XFER_RID"));

                // ビルＩＤを設定
                rec.setBillId(resultSetWrap.getString("BILL_ID"));

                // ビル履歴ＩＤを設定
                rec.setBillRid(resultSetWrap.getLongNull("BILL_RID"));

                // ビル名称を設定
                rec.setBillNm(resultSetWrap.getString("BILL_NM"));

                // ビル読み仮名称を設定
                rec.setBillKnm(resultSetWrap.getString("BILL_KNM"));

                // ビルランクＣＤを設定
                rec.setBlrankCd(resultSetWrap.getIntNull("BLRANK_CD"));

                // コード名称を設定
                // v3_1-56 変更行
                //rec.setBlrankNm(resultSetWrap.getString("CODE_PROP_NM"));
                rec.setBlrankNm(resultSetWrap.getString("BLRANK_NM"));

                // 資産管理会社ＣＤを設定
                rec.setSisnkaiBiCd(resultSetWrap.getIntNull("SISNKAI_CD"));

                // 資産管理会社履歴ＩＤを設定
                rec.setSisnkaiBiRid(resultSetWrap.getLongNull("SISNKAI_RID"));

                // 資産管理会社名称を設定
                rec.setSisnkaiNm(resultSetWrap.getString("SISNKAI_NM"));

                // 設置フロアＣＤを設定
                rec.setFloorCd(resultSetWrap.getIntNull("FLOOR_CD"));

                // 設置フロア名称を設定
                rec.setFloorNm(resultSetWrap.getString("FLOOR_NM"));

                // 機器品名ＣＤを設定
                rec.setKikiCd(resultSetWrap.getLongNull("KIKI_CD"));

                // 情報転送装置名称（共有）を設定
                rec.setXferCnm(resultSetWrap.getString("XFER_CNM"));

                // 情報転送装置名称（個別）を設定
                rec.setXferKnm(resultSetWrap.getString("XFER_KNM"));

                // 号器を設定
                rec.setGoki(resultSetWrap.getIntNull("GOKI"));

                // 資産管理会社ＣＤを設定
                rec.setSisnkaiSoCd(resultSetWrap.getIntNull("SISNKAI_SO_CD"));

                // 資産管理会社履歴ＩＤを設定
                rec.setSisnkaiSoRid(resultSetWrap.getLongNull("SISNKAI_SO_RID"));

                // 資産管理事業所ＣＤを設定
                rec.setSisnjgshCd(resultSetWrap.getIntNull("SISNJGSH_CD"));

                // 資産管理事業所履歴ＩＤを設定
                rec.setSisnjgshRid(resultSetWrap.getLongNull("SISNJGSH_RID"));

                // v3_1-56 追加開始
                // 簡易ＲＥＩＤを設定
                rec.setKanniReId(resultSetWrap.getString("KANNIRE_ID"));

                // 旧Ｂ系接続有無を設定
                rec.setObLineFlg(resultSetWrap.getIntNull("OBLINE_FLG"));

                // ＲＥ種別ＣＤを設定
                rec.setResbtCd(resultSetWrap.getIntNull("RESBT_CD"));
                // v3_1-56 追加終了

                // v3_2-365 追加開始
                // 特異情報ＩＤ（県域）を設定
                rec.setTokuiIdEigyo(resultSetWrap.getLongNull("TOKUI_ID_EIGYO"));

                // 特異情報ＩＤ（サービスセンタ）を設定
                rec.setTokuiIdSc(resultSetWrap.getLongNull("TOKUI_ID_SC"));

                // 特異情報ＩＤ（ビル）を設定
                rec.setTokuiIdBill(resultSetWrap.getLongNull("TOKUI_ID_BILL"));

                // 特異情報ＩＤ（情報転送装置）を設定
                rec.setTokuiIdXfer(resultSetWrap.getLongNull("TOKUI_ID_XFER"));

                // 特異情報ＩＤ（ＳＩＲＵ）を設定
                rec.setTokuiIdSiru(resultSetWrap.getLongNull("TOKUI_ID_SIRU"));
                // v3_2-365 追加終了

                list.add(rec);
            }
        }
        return list;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        InfoTransEquipInfoSrchReqBO paramBO = (InfoTransEquipInfoSrchReqBO) bo;
        int index = 0;
        if (paramBO.getBillId() != null) {
            // ビルＩＤを設定
            ps.setString(++index, paramBO.getBillId());
            // v3_1-56 削除開始
            //// ビルＩＤを設定
            //ps.setString(++index, paramBO.getBillId());
            // v3_1-56 削除終了
        } else {
            // ブロック支店ＣＤを設定
            ps.setInt(++index, paramBO.getSitenCd());
            // 県域支店ＣＤを設定
            ps.setInt(++index, paramBO.getEigyoCd());
            // サービスセンタＣＤを設定
            ps.setInt(++index, paramBO.getScCd());

            // v3_1-56 削除開始
            //// ブロック支店ＣＤを設定
            //ps.setInt(++index, paramBO.getSitenCd());
            //// 県域支店ＣＤを設定
            //ps.setInt(++index, paramBO.getEigyoCd());
            //// サービスセンタＣＤを設定
            //ps.setInt(++index, paramBO.getScCd());
            // v3_1-56 削除終了
        }

        return ps;
    }
}

/*
 * $Log: InfoTransEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */