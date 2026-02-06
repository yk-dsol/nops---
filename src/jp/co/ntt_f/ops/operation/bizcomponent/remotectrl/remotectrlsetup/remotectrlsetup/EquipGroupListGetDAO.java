package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.RelayFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.IEquipGroupListGetBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.ListInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備群リストの取得永続化データアクセスオブジェクトクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/3 CWK2-0096 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/3/3 藤本 薫 CWK2-0096 SI3 SQL改善
 */
public class EquipGroupListGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipGroupListGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備群リストの取得";

    // CWK2-0096 SI3 修正開始
    // /**
    //  * ヒント句です。
    //  */
    // private static final String HINT = DBUtil.createSelHint("",
    //     "EquipGroupListGetDAO");

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint
        ("USE_NL(A B C D E F) INDEX(A E_SOTI_N2) INDEX(B E_SOTIGN_P) INDEX(C E_STFOOR_P) INDEX(D E_SISNKAI_N1)"
        + " INDEX(E E_MULTIPURP_CODE_N1) INDEX(F E_SERIAL_N1 )", "EquipGroupListGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint
        ("USE_NL(A B C D E) INDEX(A E_SOTI_N2) INDEX(B E_SOTIGN_P) INDEX(C E_STFOOR_P)"
        + " INDEX(D E_SISNKAI_N1) INDEX(E E_MULTIPURP_CODE_N1) ", "EquipGroupListGetDAO");
    // CWK2-0096 SI3 修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(EquipGroupListGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     */
    public EquipGroupListGetDAO(String newUserId) {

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

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        // CWK2-0096 SI3 修正行
        // sb.append(HINT);
        sb.append(HINT1);
        sb.append(" DISTINCT A.A_SOTIGN_CD ");  // 装置群ＣＤ
        sb.append(", B.A_SOTIGN_NM ");          // 装置群名称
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

        sb.append(" UNION");   // UNION結合

        // CWK2-0096 SI3 修正開始
        // sb.append(" SELECT");
        sb.append(" SELECT ");
        sb.append(HINT2);
        // CWK2-0096 SI3 修正終了
        sb.append(" DISTINCT A.A_SOTIGN_CD ");  // 装置群ＣＤ
        sb.append(", B.A_SOTIGN_NM ");          // 装置群名称
        sb.append(" FROM ");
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

        sb.append(" UNION");   // UNION結合

        // CWK2-0096 SI3 修正開始
        // sb.append(" SELECT");
        sb.append(" SELECT ");
        sb.append(HINT2);
        // CWK2-0096 SI3 修正終了
        sb.append(" DISTINCT A.A_SOTIGN_CD ");  // 装置群ＣＤ
        sb.append(", B.A_SOTIGN_NM ");          // 装置群名称
        sb.append(" FROM ");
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

        sb.append(" ORDER BY A_SOTIGN_CD");         // 装置群ＣＤ　昇順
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

                ListInfoBO rec = new ListInfoBO();

                // （装置群）装置群ＣＤを設定
                rec.setCd(resultSetWrap.getIntNull("A_SOTIGN_CD"));

                // （装置群）装置群名称を設定
                rec.setNm(resultSetWrap.getString("A_SOTIGN_NM"));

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

        IEquipGroupListGetBO equipGroupListGetBO = (IEquipGroupListGetBO) bo;
        int index = 0;

        //（監視装置）ビルＩＤを設定
        ps.setString(++index, equipGroupListGetBO.getBillId());
        ps.setString(++index, equipGroupListGetBO.getBillId());
        ps.setString(++index, equipGroupListGetBO.getBillId());

        return ps;
    }
}

/*
 * $Log: EquipGroupListGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */