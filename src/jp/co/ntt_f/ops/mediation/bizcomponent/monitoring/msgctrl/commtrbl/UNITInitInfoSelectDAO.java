package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//v2_3 削除行
//// CWK2-0084 SP 追加行
//import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
//v2_3 追加行
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ユニット初期情報検索クラスです。</p>
 * <p>[詳 細] 検索キーは センタ接続装置ＩＤ です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/19 CWK2-0084 SP 対応。
 *            2007/05/09 v2_3 変更
 *            2007/05/30 CW23-0363 SI バグ修正
 *            2008/01/09 v3_2-35 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/04/19 伴 宏瑛 CWK2-0084 SP バグ修正
 * @author 2007/05/09 山田 直樹 v2_3 RE-S追加対応
 * @author 2007/05/30 山田 直樹 CW23-0363 SI バグ修正
 * @author 2008/01/09 李 哲換 v3_2-35 変更
 */
final class UNITInitInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UNITInitInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＵＮＩＴ初期情報取得処理";

    // v3_2-35 修正開始
    /**
     * ヒント句です。
     */
    // v2_3 変更行
    //private static final String HINT = DBUtil.createSelHint("", "UNITInitInfoSelectDAO");
    //private static final String HINT = DBUtil.createSelHint("INDEX(E_XFERUNIT E_XFERUNIT_N7) INDEX(E_XFER E_XFER_N6)" 
    //		+ " INDEX(E_SISNKAI E_SISNKAI_N1) INDEX(E_SISNJGSH E_SISNJGSH_N1) INDEX(E_TAIO_BUNRUI E_TAIO_BUNRUI_P) INDEX(E_STFOOR E_STFOOR_P)"
	//		+ " USE_NL(E_XFER E_SISNKAI E_SISNJGSH E_TAIO_BUNRUI E_STFOOR E_MULTIPURP_CODE) ", "UNITInitInfoSelectDAO");
    private static final String HINT = DBUtil.createSelHint(" LEADING(E_XFERUNIT) "
            + "INDEX(E_XFERUNIT E_XFERUNIT_N7) "
            + "INDEX(E_XFER E_XFER_N2) "
            + "INDEX(E_SISNKAI E_SISNKAI_N2) "
            + "INDEX(E_SISNJGSH E_SISNJGSH_N1) "
            + "INDEX(E_STFOOR E_STFOOR_P) "
            + "USE_NL(E_XFER E_SISNKAI E_SISNJGSH E_STFOOR)", "UNITInitInfoSelectDAO");

    
    // v2_3 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT2 = DBUtil.createSelHint("INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) ","UNITInitInfoSelectDAO");
    
    /**
     * ヒント句です。
     */
    //private static final String HINT3 = DBUtil.createSelHint("INDEX(E_SISNKAI E_SISNKAI_N1) INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //		+ " INDEX(E_SITEN E_SITEN_N1) INDEX(E_EIGYO E_EIGYO_N1) INDEX(E_SC E_SC_N1)"
	//		+ " USE_NL( E_SISNKAI E_KIKIBILL E_SITEN E_SC E_EIGYO)","UNITInitInfoSelectDAO");
    private static final String HINT3 = DBUtil.createSelHint(" LEADING(E_KIKIBILL) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N7) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(E_SISNKAI E_SISNKAI_N1) "
            + "USE_NL(E_SITEN E_EIGYO E_SC E_SISNKAI) ", "UNITInitInfoSelectDAO");
    // v2_3 追加終了
    // v3_2-35 修正終了


    /**
     * ユニット情報検索ＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        "SELECT" + HINT
        +   " E_XFERUNIT.A_CENTER_DIV_ID,"                                       // 情報転送装置ユニットテーブル取得項目
        +   " E_XFERUNIT.A_XFER_ID,"                                             //
        +   " E_XFERUNIT.A_XFERUNIT_ID,"                                         //
        +   " E_XFERUNIT.A_HOST_NM,"                                             //
        +   " E_XFERUNIT.A_XFERUNIT_ID AS A_SOTI_ID,"                            //
        +   " E_XFERUNIT.A_XFERUNIT_RID AS A_KSOUCHI_RID,"                       //
        +   " E_XFERUNIT.A_BILL_ID,"                                             //
        //v3_2-35 削除行
        //+   " E_XFERUNIT.A_TAIOUBUNRUI_CD,"                                      //
        +   " E_XFERUNIT.A_FLOOR_CD,"                                            //
        +   " E_XFERUNIT.A_SISNKAI_CD,"                                          //
        +   " E_XFERUNIT.A_SISNJGHB_CD,"                                         //
        +   " E_XFERUNIT.A_SISNJGBU_CD,"                                         //
        +   " E_XFERUNIT.A_SISNJGSH_CD,"                                         //
        +   " BILL_INFO.A_BILL_RID,"                                             // ビルテーブル取得項目
        +   " BILL_INFO.A_BLRANK_CD,"                                            //
        +   " BILL_INFO.A_SISNKAI_RID AS A_SISNKAI_BK_RID,"                      //
        +   " BILL_INFO.A_SITEN_CD,"                                             //
        +   " BILL_INFO.A_SITEN_RID,"                                            //
        +   " BILL_INFO.A_EIGYO_CD,"                                             //
        +   " BILL_INFO.A_EIGYO_RID,"                                            //
        +   " BILL_INFO.A_SC_CD,"                                                //
        +   " BILL_INFO.A_SC_RID,"                                               //
        //v3_2-35 追加行
        +   " BILL_INFO.A_SISNKAI_CD AS BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
        //v3_2-35 削除行
        //+   " E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM,"                                   // 対応分類テーブル取得項目
        +   " E_STFOOR.A_FLOOR_NM,"                                              // 設置フロアテーブル取得項目
        +   " E_SISNKAI.A_SISNKAI_RID AS A_SISNKAI_SO_RID,"                      // 資産管理会社テーブル取得項目
        +   " E_SISNJGSH.A_SISNJGSH_RID"                                         // 資産管理事業所テーブル取得項目
        + " FROM"                                                                //
        +   " E_XFERUNIT"                                                        //
    // CWK2-0084 SP 追加開始
        +     " INNER JOIN E_XFER ON"                                            //
        +     " ("                                                               //
        +       " E_XFER.A_XFER_ID = E_XFERUNIT.A_XFER_ID"                       //
        +     " AND"                                                             //
        // CW23-0363 SI変更行
        //+       " E_XFER.A_RESBT_CD in"                                          //
        +       " TO_CHAR(E_XFER.A_RESBT_CD) in"                                          //
		//  v2_3 変更開始
		//+         " (" + ReSbtCdConstants.MURE1                                  //
		//+         ", " + ReSbtCdConstants.MURE2                                  //
		//+         ", " + ReSbtCdConstants.NEW_IMRE_A                             //
		//+         ", " + ReSbtCdConstants.NEW_IMRE_B                             //
		//+         ", " + ReSbtCdConstants.MURE_R                                 //
		//+         ", " + ReSbtCdConstants.TEMP_RE + ")"                          //
		+         " ("                                                             //
		// v2_3 変更行
		//+           " SELECT"                                                      //
		+           " SELECT" + HINT2                                                //
		+             " A_CODE_PROP"                                                 //
		+           " FROM"                                                          //
		+             " E_MULTIPURP_CODE"                                            //
		+           " WHERE"                                                         //
		// CW23-0363 SI変更行
		//+             " A_MULTCODE_ID = " + MultipurpCodeManager.HIGH_TRANS_EQUIP_RE //
		+             " A_MULTCODE_ID = '" + MultipurpCodeManager.HIGH_TRANS_EQUIP_RE + "'" //
		+             "  AND A_YUKO_FROM_DT <= SYSDATE"                              //
		+             "  AND A_YUKO_END_DT > SYSDATE"                                //
		+         " )"                                                               //
        // v2_3 変更終了
        +     " AND"                                                             //
        +       " E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON           //
        +     " )"                                                               //
    // CWK2-0084 SP 追加終了
        +     " INNER JOIN E_SISNKAI ON"                                         // 資産管理会社テーブル結合
        +     " ("                                                               //
        +       " E_SISNKAI.A_SISNKAI_CD = E_XFERUNIT.A_SISNKAI_CD"              //
        +     " AND"                                                             //
        +       " E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON        //
        +     " )"                                                               //
        +     " INNER JOIN E_SISNJGSH ON"                                        // 資産管理事業所テーブル結合
        +     " ("                                                               //
        +       " E_SISNJGSH.A_SISNJGSH_CD = E_XFERUNIT.A_SISNJGSH_CD"           //
        +     " AND"                                                             //
        +       " E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON       //
        +     " )"                                                               //
        //v3_2-35 削除開始
        //+     " LEFT JOIN E_TAIO_BUNRUI ON"                                      // 対応分類テーブル結合
        //+     " ("                                                               //
        //+       " E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD = E_XFERUNIT.A_TAIOUBUNRUI_CD"  //
        //+     " )"                                                               //
        //v3_2-35 削除終了
        +     " INNER JOIN E_STFOOR ON"                                          // 設置フロアテーブル結合
        +     " ("                                                               //
        +       " E_STFOOR.A_FLOOR_CD = E_XFERUNIT.A_FLOOR_CD"                   //
        +     " )"                                                               //
        +     " INNER JOIN"                                                      // ビル情報テーブル結合
        +     " ("                                                               // (ビル+
		// v2_3変更行
        //+       " SELECT"                                                        //  ブロック支店、
        +       " SELECT" + HINT3                                                 //  ブロック支店、
        +         " E_KIKIBILL.A_BILL_ID,"                                       //  県域支店、
        +         " E_KIKIBILL.A_BILL_RID,"                                      //  サービスセンタ、
        +         " E_KIKIBILL.A_SITEN_CD,"                                      //  資産管理会社テーブル結合)
        +         " E_KIKIBILL.A_EIGYO_CD,"                                      //
        +         " E_KIKIBILL.A_SC_CD,"                                         //
        +         " E_KIKIBILL.A_BLRANK_CD,"                                     //
        //v3_2-35 追加行
        +         " E_KIKIBILL.A_SISNKAI_CD,"                                    // 資産管理会社ＣＤ（ビル）
        +         " E_SITEN.A_SITEN_RID,"                                        //
        +         " E_EIGYO.A_EIGYO_RID,"                                        //
        +         " E_SC.A_SC_RID,"                                              //
        +         " E_SISNKAI.A_SISNKAI_RID"                                     //
        +       " FROM"                                                          //
        +         " E_KIKIBILL"                                                  //
        +           " INNER JOIN E_SITEN ON"                                     //
        +           " ("                                                         //
        +             " E_SITEN.A_SITEN_CD = E_KIKIBILL.A_SITEN_CD"              //
        +           " AND"                                                       //
        +             " E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON    //
        +           " )"                                                         //
        +           " INNER JOIN E_EIGYO ON"                                     //
        +           " ("                                                         //
        +             " E_EIGYO.A_EIGYO_CD = E_KIKIBILL.A_EIGYO_CD"              //
        +           " AND"                                                       //
        +             " E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON    //
        +           " )"                                                         //
        +           " INNER JOIN E_SC ON"                                        //
        +           " ("                                                         //
        +             " E_SC.A_SC_CD = E_KIKIBILL.A_SC_CD"                       //
        +           " AND "                                                      //
        +             " E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON       //
        +           " )"                                                         //
        +           " INNER JOIN E_SISNKAI ON "                                  //
        +           " ("                                                         //
        +             " E_SISNKAI.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD"        //
        +           " AND"                                                       //
        +             " E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON  //
        +           " )"                                                         //
        +       " WHERE"                                                         //
        +         " E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON     //
        +     " )"                                                               //
        +     " BILL_INFO ON"                                                    //
        +     " ("                                                               //
        +       " BILL_INFO.A_BILL_ID = E_XFERUNIT.A_BILL_ID"                    //
        +     " )"                                                               //
        + " WHERE"                                                               //
        +   " E_XFERUNIT.A_CENTER_DIV_ID = ?"                                    // 検索キー①：
        + " AND "                                                                //  センタ接続装置ＩＤ
        +   " E_XFERUNIT.A_XFERUNIT_SBT = ?"                                     // 検索キー②：
        + " AND"                                                                 //  情報転送装置ユニット種別
        +   " E_XFERUNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON           //
        + " ORDER BY"                                                            //
        +   " E_XFERUNIT.A_XFERUNIT_ID";                                         //

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UNITInitInfoSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public UNITInitInfoSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] ＵＮＩＴ情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ＵＮＩＴ情報検索ビジネスオブジェクト
     * @return SELECT_SQL ＵＮＩＴ情報検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
       return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] ユニット情報取得のキーは ホスト名：hostNm です。
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        final int paramCenterDivId = 1;
        final int paramXferUnitSbt = 2;

        UNITInfoSelectBO unitInitInfoSelectBO = (UNITInfoSelectBO) newBo;
        newPs.setString(paramCenterDivId, unitInitInfoSelectBO.getCenterDivId());
        newPs.setInt(paramXferUnitSbt, unitInitInfoSelectBO.getXferUnitSbt());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] ユニット情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(newRs);

        while (wrap.next()) {
            UNITInfoSelectBO unitInfo = new UNITInfoSelectBO();

            unitInfo.setCenterDivId(wrap.getString("A_CENTER_DIV_ID"));
            unitInfo.setXferId(wrap.getString("A_XFER_ID"));
            unitInfo.setHostNm(wrap.getString("A_HOST_NM"));
            unitInfo.setBillId(wrap.getString("A_BILL_ID"));
            unitInfo.setFloorCd(wrap.getShort("A_FLOOR_CD"));
            //v3_2-35 削除行
            //unitInfo.setTaioubunruiCd(wrap.getShortNull("A_TAIOUBUNRUI_CD"));
            unitInfo.setSisnkaiSoCd(wrap.getShort("A_SISNKAI_CD"));
            unitInfo.setSisnjghbCd(wrap.getShort("A_SISNJGHB_CD"));
            unitInfo.setSisnjgbuCd(wrap.getShort("A_SISNJGBU_CD"));
            unitInfo.setSisnjgshCd(wrap.getInt("A_SISNJGSH_CD"));
            unitInfo.setBillRid(wrap.getLong("A_BILL_RID"));
            unitInfo.setBlrankCd(wrap.getByteNull("A_BLRANK_CD"));
            unitInfo.setSisnkaiBkRid(wrap.getLongNull("A_SISNKAI_BK_RID"));
            unitInfo.setSotiId(wrap.getString("A_SOTI_ID"));
            unitInfo.setKsouchiRid(wrap.getLong("A_KSOUCHI_RID"));
            unitInfo.setSitenCd(wrap.getShortNull("A_SITEN_CD"));
            unitInfo.setEigyoCd(wrap.getShortNull("A_EIGYO_CD"));
            unitInfo.setScCd(wrap.getShortNull("A_SC_CD"));
            unitInfo.setFloorNm(wrap.getString("A_FLOOR_NM"));
            //v3_2-35 削除行
            //unitInfo.setTaioubunruiNm(wrap.getString("A_TAIOUBUNRUI_NM"));
            unitInfo.setSitenRid(wrap.getLongNull("A_SITEN_RID"));
            unitInfo.setEigyoRid(wrap.getLongNull("A_EIGYO_RID"));
            unitInfo.setScRid(wrap.getLongNull("A_SC_RID"));
            unitInfo.setSisnkaiSoRid(wrap.getLong("A_SISNKAI_SO_RID"));
            unitInfo.setSisnjgshRid(wrap.getLong("A_SISNJGSH_RID"));
            //v3_2-35 追加行
            unitInfo.setSisnkaiBillCd(wrap.getShortNull("BILL_SISNKAI_CD"));        // 資産管理会社ＣＤ（ビル）
            list.add(unitInfo);
        }

        return list;
    }

}

/*
 * $Log: UNITInitInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */