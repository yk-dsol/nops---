package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自OPC内の停電警報詳細を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/01/31 v2_2-18 新規
 *            2007/03/23 CW22-0217 SIバグ修正
 *            2007/04/04 CW22-0201 SIバグ修正
 *            2007/04/25 CW22-0340 SIバグ修正
 *            2008/02/14 v3_2-35 変更。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/31 山田 直樹 v2_2-18 初版
 * @author 2007/03/23 山田 直樹 CW22-0217 SIバグ修正
 * @author 2007/04/04 山田 直樹 CW22-0201 SIバグ修正
 * @author 2007/04/25 山田 直樹 CW22-0340 SIバグ修正
 * @author 2008/02/14 李 哲換 v3_2-35 変更
 * @see AbstractSelectDAO
 */
public final class SelectKeihoPrimePowerfailDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihoPrimePowerfailDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内停電警報詳細検索処理";

    /**
     * 監視装置用ヒント句です。
     */
    //CW22-0201 SI変更開始
    //private static final String HINT =
    //    DBUtil.createSelHint("LEADING(KEIHOR) USE_NL(TEIDEN SOTI KAI ) INDEX(TEIDEN E_BILTEIDEN_MNG_U1) INDEX(SOTI E_SOTI_P) "
    //            + "INDEX(KAI E_SISNKAI_P) INDEX(KEIHOR E_KEIHOR_P)", "SelectKeihoPrimePowerfailDAO");
    
    private static final String HINT1 =
        DBUtil.createSelHint("LEADING(V_SISN) INDEX(BTEIDEN E_BILTEIDEN_MNG_N1) ",
        		"SelectKeihoPrimePowerfailDAO");
    
    private static final String HINT2 =
        DBUtil.createSelHint("LEADING(V_SOTI) INDEX(E_SISNKAI E_SISNKAI_N1) ",
        		"SelectKeihoPrimePowerfailDAO");
    
    private static final String HINT3 =
        DBUtil.createSelHint("LEADING(V_KEIHOR) INDEX(SOTI E_SOTI_N1) ",
        		"SelectKeihoPrimePowerfailDAO");
    
    private static final String HINT4 =
        //v3_2-35 修正行
        //DBUtil.createSelHint("LEADING(KEIHOR) INDEX(TEIDEN E_BILTEIDEN_MNG_N1) INDEX(CHIKI E_CHIKI_N2) INDEX(BUNRUI E_TAIO_BUNRUI_P)",
        DBUtil.createSelHint("LEADING(KEIHOR) INDEX(TEIDEN E_BILTEIDEN_MNG_N1) ",
        		"SelectKeihoPrimePowerfailDAO");
    //CW22-0201 SI変更終了


    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKeihoPrimePowerfailDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeihoPrimePowerfailDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        //CW22-0201 SI変更開始
		//sb.append("SELECT ");
		//sb.append(HINT + " ");
		//
		//sb.append("SOTI.A_SOTI_ID, ");
		//sb.append("SOTI.A_FLOOR_CD, ");
		//sb.append("SOTI.A_SOTI_IF_CD, ");
		//sb.append("SOTI.A_SISNJGSH_CD, ");
		//sb.append("KAI.A_SISNKAI_CD, ");
		//sb.append("KAI.A_GYK_FLG, ");
		//sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
		//sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
		//sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
		//sb.append("TEIDEN.A_SYO_TKEIHO_HAT_ID, ");
		//sb.append("TEIDEN.A_SYO_TKEIHO_HAT_DT, ");
		//sb.append("TEIDEN.A_SYO_TKEIHO_HAT_DT_SBT, ");
		//sb.append("TEIDEN.A_SYO_TKEIHO_HAT_KAKU_DT, ");
		//sb.append("TEIDEN.A_SYO_TKEIHO_FUK_ID, ");
		//sb.append("TEIDEN.A_SYO_TKEIHO_FUK_KAKU_DT, ");
		//sb.append("TEIDEN.A_TIDEN_NUM, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_HAT_ID, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_HAT_DT, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_HAT_DT_SBT, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_HAT_KAKU_DT, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_FUK_ID, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_FUK_DT, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_FUK_DT_SBT, ");
		//sb.append("TEIDEN.A_SAI_TKEIHO_FUK_KAKU_DT, ");
		//sb.append("TEIDEN.A_TOTAL_SEC, ");
		//sb.append("TEIDEN.A_TOTAL_DT_SBT ");
		//
		//sb.append("FROM ");
		//sb.append(bo.getUseSchemaName());
		//sb.append("E_SOTI SOTI, ");
		//sb.append("E_SISNKAI KAI, ");
		//sb.append(bo.getUseSchemaName());
		//sb.append("E_KEIHOR KEIHOR, ");
		//sb.append(bo.getUseSchemaName());
		//sb.append("E_BILTEIDEN_MNG TEIDEN ");
		//
		//sb.append("WHERE ");
		//sb.append("TEIDEN.A_BILL_ID = ? AND ");
		////CW22-0217 SI追加開始
		//sb.append("(KEIHOR.A_KEIHO_ID = TEIDEN.A_SAI_TKEIHO_FUK_ID OR ");
		//sb.append("KEIHOR.A_KEIHO_ID = TEIDEN.A_SAI_TKEIHO_HAT_ID) AND ");
		////CW22-0217 SI追加終了
		//sb.append("KEIHOR.A_KEIHO_ID = ? AND ");
		//sb.append("SOTI.A_KSOUCHI_RID = KEIHOR.A_KSOUCHI_RID AND ");
		//sb.append("KAI.A_SISNKAI_RID = KEIHOR.A_SISNKAI_SO_RID ");
        
        sb.append("SELECT ");
        sb.append(HINT1 + " ");
        
		sb.append("V_SISN.A_SOTI_ID, ");
		sb.append("V_SISN.A_FLOOR_CD, ");
		sb.append("V_SISN.A_SOTI_IF_CD, ");
		sb.append("V_SISN.A_SISNKAI_CD, ");
		sb.append("V_SISN.A_SISNJGSH_CD, ");
		sb.append("V_SISN.A_GYK_FLG, ");
		sb.append("V_SISN.A_KEIHO_SIBT_CD, ");
		sb.append("V_SISN.A_TAIOUBUNRUI_CD, ");
		sb.append("V_SISN.A_TAIOUBUNRUI_NM, ");
        //v3_2-35 削除開始
		//sb.append("V_SISN.N_TAIOUBUNRUI_CD, ");
		//sb.append("V_SISN.N_TAIOUBUNRUI_NM, ");
        //v3_2-35 削除終了
		sb.append("BTEIDEN.A_SYO_TKEIHO_HAT_ID, ");
		sb.append("BTEIDEN.A_SYO_TKEIHO_HAT_DT, ");
		sb.append("BTEIDEN.A_SYO_TKEIHO_HAT_DT_SBT, ");
		sb.append("BTEIDEN.A_SYO_TKEIHO_HAT_KAKU_DT, ");
		sb.append("BTEIDEN.A_SYO_TKEIHO_FUK_ID, ");
		sb.append("BTEIDEN.A_SYO_TKEIHO_FUK_KAKU_DT, ");
		sb.append("BTEIDEN.A_TIDEN_NUM, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_HAT_ID, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_HAT_DT, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_HAT_DT_SBT, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_HAT_KAKU_DT, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_FUK_ID, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_FUK_DT, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_FUK_DT_SBT, ");
		sb.append("BTEIDEN.A_SAI_TKEIHO_FUK_KAKU_DT, ");
		sb.append("BTEIDEN.A_TOTAL_SEC, ");
		sb.append("BTEIDEN.A_TOTAL_DT_SBT ");
        
		sb.append("FROM ");
		sb.append("(SELECT * FROM ");
		sb.append("(SELECT ");
		sb.append(HINT2 + " ");
		sb.append("V_SOTI.A_BILL_ID, ");
		sb.append("V_SOTI.A_SOTI_ID, ");
		sb.append("V_SOTI.A_KEIHOUSBT_CD, ");
		sb.append("V_SOTI.A_KEIHOU_CD, ");
		sb.append("V_SOTI.A_KEIHO_SIBT_CD, ");
		sb.append("V_SOTI.A_TAIOUBUNRUI_CD, ");
		sb.append("V_SOTI.A_TAIOUBUNRUI_NM, ");
        //v3_2-35 削除開始
		//sb.append("V_SOTI.N_TAIOUBUNRUI_CD, ");
		//sb.append("V_SOTI.N_TAIOUBUNRUI_NM, ");
        //v3_2-35 削除終了
		sb.append("V_SOTI.A_FLOOR_CD, ");
		sb.append("V_SOTI.A_SOTI_IF_CD, ");
		sb.append("V_SOTI.A_SISNKAI_CD, ");
		sb.append("V_SOTI.A_SISNJGSH_CD, ");
		sb.append("SISN.A_GYK_FLG ");
		sb.append("FROM ");
		sb.append("(SELECT * FROM ");
		sb.append("(SELECT ");
		sb.append(HINT3 + " ");
		sb.append("V_KEIHOR.A_BILL_ID, ");
		sb.append("V_KEIHOR.A_SOTI_ID, ");
		sb.append("V_KEIHOR.A_KEIHOUSBT_CD, ");
		sb.append("V_KEIHOR.A_KEIHOU_CD, ");
		sb.append("V_KEIHOR.A_KEIHO_SIBT_CD, ");
		sb.append("V_KEIHOR.A_TAIOUBUNRUI_CD, ");
		sb.append("V_KEIHOR.A_TAIOUBUNRUI_NM, ");
        //v3_2-35 削除開始
		//sb.append("V_KEIHOR.N_TAIOUBUNRUI_CD, ");
		//sb.append("V_KEIHOR.N_TAIOUBUNRUI_NM, ");
        //v3_2-35 削除終了
		sb.append("SOTI.A_FLOOR_CD, ");
		sb.append("SOTI.A_SOTI_IF_CD, ");
		sb.append("SOTI.A_SISNKAI_CD, ");
		sb.append("SOTI.A_SISNJGSH_CD ");
		sb.append("FROM ");
		sb.append("(SELECT ");
		sb.append(HINT4 + " ");
		sb.append("TEIDEN.A_BILL_ID, ");
		sb.append("TEIDEN.A_SOTI_ID, ");
		sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
		sb.append("KEIHOR.A_KEIHOU_CD, ");
		sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
		sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        //v3_2-35 修正行
		//sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM ");
        //v3_2-35 削除開始
		//sb.append("CHIKI.A_TAIOUBUNRUI_CD N_TAIOUBUNRUI_CD, ");
		//sb.append("BUNRUI.A_TAIOUBUNRUI_NM N_TAIOUBUNRUI_NM ");
        //v3_2-35 削除終了
		sb.append("FROM ");
		//CW22-0340 SI追加行
		sb.append(bo.getUseSchemaName());
		sb.append("E_BILTEIDEN_MNG TEIDEN, ");
		//CW22-0340 SI追加行
		sb.append(bo.getUseSchemaName());
        //v3_2-35 修正行
		//sb.append("E_KEIHOR KEIHOR, ");
        sb.append("E_KEIHOR KEIHOR ");
		//CW22-0340 SI追加行
        //v3_2-35 削除開始
		//sb.append(bo.getUseSchemaName());
		//sb.append("E_CHIKI CHIKI, ");
		//sb.append("E_TAIO_BUNRUI BUNRUI ");
        //v3_2-35 削除終了
		
		sb.append("WHERE ");
		sb.append("(TEIDEN.A_BILL_ID  = ? ) AND ");
		sb.append("(KEIHOR.A_KEIHO_ID  = ? ) AND ");
		sb.append("((KEIHOR.A_KEIHO_ID = TEIDEN.A_SAI_TKEIHO_HAT_ID) OR ");
        //v3_2-35 修正行
		//sb.append("(KEIHOR.A_KEIHO_ID = TEIDEN.A_SAI_TKEIHO_FUK_ID)) AND ");
        sb.append("(KEIHOR.A_KEIHO_ID = TEIDEN.A_SAI_TKEIHO_FUK_ID)) ");
        //v3_2-35 削除開始
		//sb.append("(KEIHOR.A_SOTI_ID   = CHIKI.A_SOTI_ID(+)) AND ");
		//sb.append("(KEIHOR.A_KEIHOUSBT_CD   = CHIKI.A_KEIHOUSBT_CD(+)) AND ");
		//sb.append("(KEIHOR.A_KEIHOU_CD   = CHIKI.A_KEIHOU_CD(+)) AND ");
		//sb.append("(CHIKI.A_TAIOUBUNRUI_CD = BUNRUI.A_TAIOUBUNRUI_CD(+)) ");
        //v3_2-35 削除終了
		sb.append(") V_KEIHOR, ");
		//CW22-0340 SI追加行
		sb.append(bo.getUseSchemaName());
		sb.append("E_SOTI SOTI ");
		
		sb.append("WHERE ");
		sb.append("(V_KEIHOR.A_SOTI_ID = SOTI.A_SOTI_ID ) ");
		sb.append("ORDER BY ");
		sb.append("SOTI.A_YUKO_FROM_DT DESC) ");
		sb.append("WHERE ");
		sb.append("(ROWNUM = 1)) V_SOTI , ");
		sb.append("E_SISNKAI SISN ");
		sb.append("WHERE ");
		sb.append("(V_SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD ) ");
		sb.append("ORDER BY ");
		sb.append("SISN.A_YUKO_FROM_DT DESC ) V_SISN ");
		sb.append("WHERE ");
		sb.append("(ROWNUM = 1)) V_SISN, ");
		//CW22-0340 SI追加行
		sb.append(bo.getUseSchemaName());
		sb.append("E_BILTEIDEN_MNG BTEIDEN ");
		sb.append("WHERE ");
		sb.append("(BTEIDEN.A_BILL_ID = V_SISN.A_BILL_ID) AND ");
		sb.append("(BTEIDEN.A_SOTI_ID = V_SISN.A_SOTI_ID) ");
        //CW22-0201 SI変更終了

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());
        ps.setLong(index++, bo.getKeihoId());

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

        List list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            ResultPowerfailDetailBO row = new ResultPowerfailDetailBO();

            row.setKansiId(rsw.getString("A_SOTI_ID"));
            row.setFloorCd(rsw.getIntNull("A_FLOOR_CD"));
            row.setSotiIfCd(rsw.getIntNull("A_SOTI_IF_CD"));
            row.setSisnkaiOfficeCd(rsw.getIntNull("A_SISNJGSH_CD"));
            row.setSisnkaiSoCd(rsw.getIntNull("A_SISNKAI_CD"));
            row.setGyksotiFlg(rsw.getIntNull("A_GYK_FLG"));
            row.setKeihoSibtCd(rsw.getIntNull("A_KEIHO_SIBT_CD"));
            //v3_2-35 修正開始
            ////CW22-0201 SI変更開始
            ////row.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD"));
            ////row.setTaioubunruiNm(rsw.getString("A_TAIOUBUNRUI_NM"));
            ////地気Enの対応分類CDが存在しない場合、警報履歴Enの対応分類を設定
            //if (rsw.getIntNull("N_TAIOUBUNRUI_CD") == NullValueConstants.INT_NULL) {
            //    row.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD"));
            //    row.setTaioubunruiNm(rsw.getString("A_TAIOUBUNRUI_NM"));
            ////地気Enの対応分類CDが存在する場合、地気Enの対応分類を設定
            //} else {
            //    row.setTaioubunruiCd(rsw.getIntNull("N_TAIOUBUNRUI_CD"));
            //    row.setTaioubunruiNm(rsw.getString("N_TAIOUBUNRUI_NM"));
            //}
            ////CW22-0201 SI変更終了
            row.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD"));
            row.setTaioubunruiNm(rsw.getString("A_TAIOUBUNRUI_NM"));
            //v3_2-35 修正終了
            row.setFirstGenId(rsw.getLongNull("A_SYO_TKEIHO_HAT_ID"));
            row.setFirstGenDate(rsw.getTimestamp("A_SYO_TKEIHO_HAT_DT"));
            row.setFirstGenDateFlg(rsw.getIntNull("A_SYO_TKEIHO_HAT_DT_SBT"));
            row.setFirstGenKakuDate(rsw.getTimestamp("A_SYO_TKEIHO_HAT_KAKU_DT"));
            row.setFirstRestId(rsw.getLongNull("A_SYO_TKEIHO_FUK_ID"));
            row.setFirstRestKakuDate(rsw.getTimestamp("A_SYO_TKEIHO_FUK_KAKU_DT"));
            row.setTeidenNum(rsw.getIntNull("A_TIDEN_NUM"));
            row.setLatestGenId(rsw.getLongNull("A_SAI_TKEIHO_HAT_ID"));
            row.setLatestGenDate(rsw.getTimestamp("A_SAI_TKEIHO_HAT_DT"));
            row.setLatestGenDateFlg(rsw.getIntNull("A_SAI_TKEIHO_HAT_DT_SBT"));
            row.setLatestGenKakuDate(rsw.getTimestamp("A_SAI_TKEIHO_HAT_KAKU_DT"));
            row.setLatestRestId(rsw.getLongNull("A_SAI_TKEIHO_FUK_ID"));
            row.setLatestRestDate(rsw.getTimestamp("A_SAI_TKEIHO_FUK_DT"));
            row.setLatestRestDateFlg(rsw.getIntNull("A_SAI_TKEIHO_FUK_DT_SBT"));
            row.setLatestRestKakuDate(rsw.getTimestamp("A_SAI_TKEIHO_FUK_KAKU_DT"));
            row.setTotalSec(rsw.getIntNull("A_TOTAL_SEC"));
            row.setTotalDtSbt(rsw.getIntNull("A_TOTAL_DT_SBT"));


            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectKeihoPrimePowerfailDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */