package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RelayFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.ITargetEquipInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 対象設備情報取得データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/3 CWK2-0095 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/3/3 藤本 薫 CWK2-0095 SI3 SQL改善
 */
public class TargetEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TargetEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    // CWK2-0095 SI3 修正開始
    // /**
    //  * ヒント句です。
    //  */
    // private static final String HINT = DBUtil.createSelHint("",
    //                "TargetEquipInfoGetDAO");

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint
        ("USE_NL(A B C D E F) INDEX(A E_SOTI_N2) INDEX(B E_SOTIGN_P) INDEX(C E_STFOOR_P) INDEX(D E_SISNKAI_N1)"
        + " INDEX(E E_MULTIPURP_CODE_N1) INDEX(F E_SERIAL_N1)", "TargetEquipInfoGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint
        ("USE_NL(A B C D E) INDEX(A E_SOTI_N2) INDEX(B E_SOTIGN_P) INDEX(C E_STFOOR_P) INDEX(D E_SISNKAI_N1)"
        + " INDEX(E E_MULTIPURP_CODE_N1) ", "TargetEquipInfoGetDAO");
    // CWK2-0095 SI3 修正終了

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設備情報取得";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TargetEquipInfoGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TargetEquipInfoGetDAO(String newUserId) {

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

        ITargetEquipInfoGetBO targetEquipInfoGetBO = (ITargetEquipInfoGetBO) bo;
        // 絞込み条件
        int sotignCd = targetEquipInfoGetBO.getSotignCd();   // 装置群ＣＤ
        int floorCd = targetEquipInfoGetBO.getFloorCd();     // 設置フロアＣＤ
        int sisnkaiCd = targetEquipInfoGetBO.getSisnkaiCd(); // 資産管理会社ＣＤ

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        // CWK2-0095 SI3 修正行
        // sb.append(HINT);
        sb.append(HINT1);
        sb.append(" A.A_SITEN_CD");
        sb.append(", A.A_EIGYO_CD");
        sb.append(", A.A_SC_CD");
        sb.append(", A.A_BILL_ID");
        sb.append(", A.A_SOTI_ID");
        sb.append(", A.A_SOT_NM1");
        sb.append(", A.A_SOT_NM2");
        sb.append(", A.A_GOKI");
        sb.append(", A.A_SOTIGN_CD");
        sb.append(", B.A_SOTIGN_NM");
        sb.append(", A.A_FLOOR_CD");
        sb.append(", C.A_FLOOR_NM");
        sb.append(", A.A_SISNKAI_CD");
        sb.append(", D.A_SISNKAI_NM");
        sb.append(", A.A_SOTIKBN_CD");
        sb.append(", A.A_KIKI_CD");
        sb.append(", E.A_CODE_PROP1");
        sb.append(" FROM");
        sb.append(" E_SOTI A");
        sb.append(", E_SOTIGN B");
        sb.append(", E_STFOOR C");
        sb.append(", E_SISNKAI D");
        sb.append(", E_MULTIPURP_CODE E");
        sb.append(", E_SERIAL F");
        sb.append(" WHERE");
        sb.append(" A.A_BILL_ID = ?");  // ビルＩＤ
        sb.append(" AND A.A_GENYOU_FLG = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        // シリアル制御装置用の検索条件
        sb.append(" AND F.A_SOTI_ID = A.A_SOTI_ID");
        sb.append(" AND F.A_SEIGYOGRP_CD = A.A_SEIGYOGRP_CD");
        sb.append(" AND A.A_SOTIGN_CD = B.A_SOTIGN_CD(+)");   // 装置群ＣＤ
        sb.append(" AND A.A_FLOOR_CD = C.A_FLOOR_CD(+)");     // 設置フロア
        sb.append(" AND A.A_SISNKAI_CD = D.A_SISNKAI_CD(+)"); // 資産管理会社
        sb.append(" AND D.A_GENYOU_FLG(+) = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIKBN_CD = E.A_CODE_PROP(+)");  // 装置区分
        sb.append(" AND E.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
        sb.append("'");
        sb.append(" AND E.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND E.A_YUKO_END_DT(+) >= SYSDATE");
        // 装置群ＣＤ条件による絞込み
        if (sotignCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_SOTIGN_CD = ?");
        }
        // 設置フロアＣＤによる絞込み
        if (floorCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_FLOOR_CD = ?");
        }
        // 資産管理会社ＣＤによる絞込み
        if (sisnkaiCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_SISNKAI_CD = ?");
        }

        sb.append(" UNION");   // UNION結合

        // CWK2-0095 SI3 修正開始
        // sb.append(" SELECT");
        sb.append(" SELECT ");
        sb.append(HINT2);
        // CWK2-0095 SI3 修正終了
        sb.append(" A.A_SITEN_CD");
        sb.append(", A.A_EIGYO_CD");
        sb.append(", A.A_SC_CD");
        sb.append(", A.A_BILL_ID");
        sb.append(", A.A_SOTI_ID");
        sb.append(", A.A_SOT_NM1");
        sb.append(", A.A_SOT_NM2");
        sb.append(", A.A_GOKI");
        sb.append(", A.A_SOTIGN_CD");
        sb.append(", B.A_SOTIGN_NM");
        sb.append(", A.A_FLOOR_CD");
        sb.append(", C.A_FLOOR_NM");
        sb.append(", A.A_SISNKAI_CD");
        sb.append(", D.A_SISNKAI_NM");
        sb.append(", A.A_SOTIKBN_CD");
        sb.append(", A.A_KIKI_CD");
        sb.append(", E.A_CODE_PROP1");
        sb.append(" FROM");
        sb.append(" E_SOTI A");
        sb.append(", E_SOTIGN B");
        sb.append(", E_STFOOR C");
        sb.append(", E_SISNKAI D");
        sb.append(", E_MULTIPURP_CODE E");
        sb.append(" WHERE");
        sb.append(" A.A_BILL_ID = ?");  // ビルＩＤ
        sb.append(" AND A.A_GENYOU_FLG = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        // リレー制御装置用の検索条件
        sb.append(" AND A.A_RELAY_FLG = ");
        sb.append(RelayFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIGN_CD = B.A_SOTIGN_CD(+)");   // 装置群ＣＤ
        sb.append(" AND A.A_FLOOR_CD = C.A_FLOOR_CD(+)");     // 設置フロア
        sb.append(" AND A.A_SISNKAI_CD = D.A_SISNKAI_CD(+)"); // 資産管理会社
        sb.append(" AND D.A_GENYOU_FLG(+) = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIKBN_CD = E.A_CODE_PROP(+)");  // 装置区分
        sb.append(" AND E.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
        sb.append("'");
        sb.append(" AND E.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND E.A_YUKO_END_DT(+) >= SYSDATE");
        // 装置群ＣＤ条件による絞込み
        if (sotignCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_SOTIGN_CD = ?");
        }
        // 設置フロアＣＤによる絞込み
        if (floorCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_FLOOR_CD = ?");
        }
        // 資産管理会社ＣＤによる絞込み
        if (sisnkaiCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_SISNKAI_CD = ?");
        }

        sb.append(" UNION");   // UNION結合

        // CWK2-0095 SI3 修正開始
        // sb.append(" SELECT");
        sb.append(" SELECT ");
        sb.append(HINT2);
        // CWK2-0095 SI3 修正終了
        sb.append(" A.A_SITEN_CD");
        sb.append(", A.A_EIGYO_CD");
        sb.append(", A.A_SC_CD");
        sb.append(", A.A_BILL_ID");
        sb.append(", A.A_SOTI_ID");
        sb.append(", A.A_SOT_NM1");
        sb.append(", A.A_SOT_NM2");
        sb.append(", A.A_GOKI");
        sb.append(", A.A_SOTIGN_CD");
        sb.append(", B.A_SOTIGN_NM");
        sb.append(", A.A_FLOOR_CD");
        sb.append(", C.A_FLOOR_NM");
        sb.append(", A.A_SISNKAI_CD");
        sb.append(", D.A_SISNKAI_NM");
        sb.append(", A.A_SOTIKBN_CD");
        sb.append(", A.A_KIKI_CD");
        sb.append(", E.A_CODE_PROP1");
        sb.append(" FROM");
        sb.append(" E_SOTI A");
        sb.append(", E_SOTIGN B");
        sb.append(", E_STFOOR C");
        sb.append(", E_SISNKAI D");
        sb.append(", E_MULTIPURP_CODE E");
        sb.append(" WHERE");
        sb.append(" A.A_BILL_ID = ?");  // ビルＩＤ
        sb.append(" AND A.A_GENYOU_FLG = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        // ＭＡＣＳ３またはＭＡＣＳ４
        sb.append(" AND A.A_SOTIGN_CD = B.A_SOTIGN_CD(+)");   // 装置群ＣＤ
        sb.append(" AND A.A_FLOOR_CD = C.A_FLOOR_CD(+)");     // 設置フロア
        sb.append(" AND A.A_SISNKAI_CD = D.A_SISNKAI_CD(+)"); // 資産管理会社
        sb.append(" AND D.A_GENYOU_FLG(+) = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIKBN_CD = E.A_CODE_PROP");  // 装置区分
        sb.append(" AND E.A_MULTCODE_ID = '");
        sb.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
        sb.append("'");
        sb.append(" AND E.A_YUKO_FROM_DT <= SYSDATE");
        sb.append(" AND E.A_YUKO_END_DT >= SYSDATE");
        // 装置群ＣＤ条件による絞込み
        if (sotignCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_SOTIGN_CD = ?");
        }
        // 設置フロアＣＤによる絞込み
        if (floorCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_FLOOR_CD = ?");
        }
        // 資産管理会社ＣＤによる絞込み
        if (sisnkaiCd != NullValueConstants.INT_NULL) {
            sb.append(" AND A.A_SISNKAI_CD = ?");
        }

        sb.append(" ORDER BY");
        sb.append(" A_FLOOR_CD");
        sb.append(", A_KIKI_CD");
        sb.append(", A_GOKI");
        sb.append(", A_SISNKAI_CD");
        sb.append(", A_SOTIGN_CD");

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
            while (resultSetWrap.next()) {

                EquipInfoBO rec = new EquipInfoBO();
                rec.setSitenCd(resultSetWrap.getIntNull("A_SITEN_CD"));  // ブロック支店ＣＤ
                rec.setEigyoCd(resultSetWrap.getIntNull("A_EIGYO_CD"));  // 県域支店ＣＤ
                rec.setScCd(resultSetWrap.getIntNull("A_SC_CD"));        // サービスセンタＣＤ
                rec.setBillId(resultSetWrap.getString("A_BILL_ID"));     // ビルＩＤ
                rec.setSotiId(resultSetWrap.getString("A_SOTI_ID"));     // 監視装置ＩＤ
                rec.setSotNm1(resultSetWrap.getString("A_SOT_NM1"));     // 監視装置名称（共有）
                rec.setSotNm2(resultSetWrap.getString("A_SOT_NM2"));     // 監視装置名称（個別）
                rec.setGoki(resultSetWrap.getIntNull("A_GOKI"));         // 号器
                rec.setSotignCd(resultSetWrap.getIntNull("A_SOTIGN_CD")); // 装置群ＣＤ
                rec.setSotignNm(resultSetWrap.getString("A_SOTIGN_NM"));  // 装置群名称
                rec.setFloorCd(resultSetWrap.getIntNull("A_FLOOR_CD"));  // 設置フロアＣＤ
                rec.setFloorNm(resultSetWrap.getString("A_FLOOR_NM"));   // 設置フロア名称
                rec.setSisnkaiCd(resultSetWrap.getIntNull("A_SISNKAI_CD"));  // 資産管理会社ＣＤ
                rec.setSisnkaiNm(resultSetWrap.getString("A_SISNKAI_NM"));   // 資産管理会社名称
                rec.setSotikbnCd(resultSetWrap.getIntNull("A_SOTIKBN_CD"));  // 装置区分ＣＤ
                rec.setKikiCd(resultSetWrap.getLongNull("A_KIKI_CD"));       // 機器品名ＣＤ
                rec.setMacsEquipKbn(resultSetWrap.getString("A_CODE_PROP1")); // ＭＡＣＳ装置判定区分ＣＤ
                list.add(rec);
            }
        }
        return list;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        ITargetEquipInfoGetBO targetEquipInfoGetBO = (ITargetEquipInfoGetBO) bo;

        int sotignCd = targetEquipInfoGetBO.getSotignCd();   // 装置群ＣＤ
        int floorCd = targetEquipInfoGetBO.getFloorCd();     // 設置フロアＣＤ
        int sisnkaiCd = targetEquipInfoGetBO.getSisnkaiCd(); // 資産管理会社ＣＤ

        int index = 0;

        ps.setString(++index, targetEquipInfoGetBO.getBillId()); // ビルＩＤを設定
        if (sotignCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, sotignCd);          // 装置群ＣＤによる絞込み
        }
        if (floorCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, floorCd);          // 設置フロアＣＤを取得
        }
        if (sisnkaiCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, sisnkaiCd);        // 資産管理会社ＣＤを取得
        }
        ps.setString(++index, targetEquipInfoGetBO.getBillId()); // ビルＩＤを設定
        if (sotignCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, sotignCd);          // 装置群ＣＤによる絞込み
        }
        if (floorCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, floorCd);          // 設置フロアＣＤを取得
        }
        if (sisnkaiCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, sisnkaiCd);        // 資産管理会社ＣＤを取得
        }
        ps.setString(++index, targetEquipInfoGetBO.getBillId()); // ビルＩＤを設定
        if (sotignCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, sotignCd);          // 装置群ＣＤによる絞込み
        }
        if (floorCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, floorCd);          // 設置フロアＣＤを取得
        }
        if (sisnkaiCd != NullValueConstants.INT_NULL) {
            ps.setInt(++index, sisnkaiCd);        // 資産管理会社ＣＤを取得
        }

        return ps;
    }

}

/*
 * $Log: TargetEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */