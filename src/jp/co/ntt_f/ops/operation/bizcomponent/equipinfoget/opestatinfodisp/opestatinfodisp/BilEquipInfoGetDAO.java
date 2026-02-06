package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.BilEquipInfoSrchRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル・設備情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/25 CWK2-0013 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class BilEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル・設備情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("ORDERED USE_NL(A,B,C,D,E,F,G,H,I,J,K) INDEX(A,E_SOTI_N13) INDEX(B,E_KIKIBILL_N8) INDEX(C,E_SITEN_N1)"
        + " INDEX(D,E_EIGYO_N1) INDEX(E,E_SC_N2) INDEX(F,E_SISNKAI_N2) INDEX(G,E_MULTIPURP_CODE_N1)"
        + " INDEX(H,E_STFOOR_P) INDEX(I,E_SOTIGN_P) INDEX(J,E_SISNKAI_N2) INDEX(K,E_SISNJGSH_N1)"
        , "BilEquipInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BilEquipInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " B.A_SITEN_CD"
        + " ,B.A_EIGYO_CD"
        + " ,B.A_SC_CD"
        + " ,B.A_BILL_ID"
        + " ,B.A_BILL_NM"
        + " ,B.A_BILL_KNM"
        + " ,B.A_BLRANK_CD"
        + " ,B.A_SISNKAI_CD"
        + " ,DECODE(C.A_SITEN_NM , NULL , '？？？？？' , C.A_SITEN_NM)"
        + " ,DECODE(D.A_EIGYO_NM , NULL , '？？？？？' , D.A_EIGYO_NM)"
        + " ,DECODE(E.A_SC_NM , NULL , '？？？？？？？？？？' , E.A_SC_NM)"
        + " ,DECODE(F.A_SISNKAI_NM , NULL , '？？？？？？？？？？？？？？？？？？？？' , F.A_SISNKAI_NM)"
        + " ,G.A_CODE_PROP_NM"
        + " ,A.A_SOTI_ID"
        + " ,A.A_SOT_NM1"
        + " ,A.A_SOT_NM2"
        + " ,A.A_GOKI"
        + " ,A.A_KIKI_CD"
        + " ,A.A_SOTI_IF_CD"
        + " ,A.A_FLOOR_CD"
        + " ,A.A_SOTIGN_CD"
        + " ,A.A_SISNKAI_CD"
        + " ,A.A_SISNJGSH_CD"
        + " ,DECODE(H.A_FLOOR_NM , NULL , '？？？？？' , H.A_FLOOR_NM)"
        + " ,DECODE(I.A_SOTIGN_NM , NULL , '？？？？？？？？？？？？' , I.A_SOTIGN_NM)"
        + " ,DECODE(J.A_SISNKAI_NM , NULL , '？？？？？？？？？？？？？？？？？？？？' , J.A_SISNKAI_NM)"
        + " ,DECODE(K.A_SISNJGSH_NM , NULL , '？？？？？？？？？？？？？？？？？？？？' , K.A_SISNJGSH_NM)"
        + " FROM E_SOTI A"
        + " ,E_KIKIBILL B"
        + " ,E_SITEN C"
        + " ,E_EIGYO D"
        + " ,E_SC E"
        + " ,E_SISNKAI F"
        + " ,E_MULTIPURP_CODE G"
        + " ,E_STFOOR H"
        + " ,E_SOTIGN I"
        + " ,E_SISNKAI J"
        + " ,E_SISNJGSH K";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BilEquipInfoGetDAO(String newUserId) {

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

        StringBuffer sb = new StringBuffer(SQL);
        sb.append(" WHERE A.A_SOTI_ID = ?");
        sb.append(" AND A.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND B.A_BILL_ID = A.A_BILL_ID");
        sb.append(" AND B.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND C.A_SITEN_CD(+) = B.A_SITEN_CD");
        sb.append(" AND C.A_GENYOU_FLG(+) = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND D.A_EIGYO_CD(+) = B.A_EIGYO_CD");
        sb.append(" AND D.A_GENYOU_FLG(+) = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND E.A_SC_CD(+) = B.A_SC_CD");
        sb.append(" AND E.A_GENYOU_FLG(+) = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND F.A_SISNKAI_CD(+) = B.A_SISNKAI_CD");
        sb.append(" AND F.A_GENYOU_FLG(+) = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND G.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.BILL_RANK);
        sb.append("'");
        sb.append(" AND G.A_CODE_PROP(+) = B.A_BLRANK_CD");
        sb.append(" AND G.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND G.A_YUKO_END_DT(+) > SYSDATE");
        sb.append(" AND H.A_FLOOR_CD(+) = A.A_FLOOR_CD");
        sb.append(" AND I.A_SOTIGN_CD(+) = A.A_SOTIGN_CD");
        sb.append(" AND J.A_SISNKAI_CD(+) = A.A_SISNKAI_CD");
        sb.append(" AND J.A_GENYOU_FLG(+) = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND K.A_SISNJGSH_CD(+) = A.A_SISNJGSH_CD");
        sb.append(" AND K.A_GENYOU_FLG(+) = ");
        sb.append(GenyouFlgConstants.FLAG_ON);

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
            BilEquipInfoSrchRsltBO rec;
            int columnIndex;
            while (rs.next()) {

                columnIndex = 1;

                rec = new BilEquipInfoSrchRsltBO();
                // ブロック支店ＣＤを設定
                rec.setSitenCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 県域支店ＣＤを設定
                rec.setEigyoCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // サービスセンタＣＤを設定
                rec.setScCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // ビルＩＤを設定
                rec.setBillId(rs.getString(columnIndex));
                columnIndex++;
                // ビル名称を設定
                rec.setBillNm(rs.getString(columnIndex));
                columnIndex++;
                // ビル読み仮名を設定
                rec.setBillKnm(rs.getString(columnIndex));
                columnIndex++;
                // ビルランクＣＤを設定
                rec.setBlrankCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // ビル資産管理会社ＣＤを設定
                rec.setBilSisnkaiCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // ブロック支店名称を設定
                rec.setSitenNm(rs.getString(columnIndex));
                columnIndex++;
                // 県域支店名称を設定
                rec.setEigyoNm(rs.getString(columnIndex));
                columnIndex++;
                // サービスセンタ名称を設定
                rec.setScNm(rs.getString(columnIndex));
                columnIndex++;
                // ビル資産管理会社名称を設定
                rec.setBilSisnkaiNm(rs.getString(columnIndex));
                columnIndex++;
                // ビルランクを設定
                rec.setBlrankNm(rs.getString(columnIndex));
                columnIndex++;
                // 監視装置ＩＤを設定
                rec.setSotiId(rs.getString(columnIndex));
                columnIndex++;
                // 監視装置名称（共有）を設定
                rec.setSotNm1(rs.getString(columnIndex));
                columnIndex++;
                // 監視装置名称（個別）を設定
                rec.setSotNm2(rs.getString(columnIndex));
                columnIndex++;
                // 号器を設定
                rec.setGoki(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 機器品名ＣＤを設定
                rec.setKikiCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 設備Ｉ／Ｆ種別を設定
                rec.setSotiIfCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 設置フロアＣＤを設定
                rec.setFloorCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 装置群ＣＤを設定
                rec.setSotignCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 設備資産管理会社ＣＤを設定
                rec.setEquipSisnkaiCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 設備資産管理事業所ＣＤを設定
                rec.setEquipSisnjgshCd(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // 設置フロア名称を設定
                rec.setFloorNm(rs.getString(columnIndex));
                columnIndex++;
                // 装置群名称を設定
                rec.setSotignNm(rs.getString(columnIndex));
                columnIndex++;
                // 設備資産管理会社名称を設定
                rec.setEquipSisnkaiNm(rs.getString(columnIndex));
                columnIndex++;
                // 設備資産管理事業所名称を設定
                rec.setEquipSisnjgshNm(rs.getString(columnIndex));
                columnIndex++;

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

        OpeStatInfoItemGetReqMsgBO paramBO = (OpeStatInfoItemGetReqMsgBO) bo;
        int index = 0;
        // 監視装置IDを設定
        ps.setString(++index, paramBO.getSotiId());
        return ps;
    }
}

/*
 * $Log: BilEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */