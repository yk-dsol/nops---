package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常情報の取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class CommTroubleInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTroubleInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常情報取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CommTroubleInfoSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CommTroubleInfoSelectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 作成されたSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer bf = new StringBuffer();
        bf.append ("SELECT ");
        bf.append (HINT);
        bf.append     ("TUSIN.A_TUSHIN_CD, ");
        bf.append     ("TUSIN.A_TUSHIN_NM, ");
        bf.append     ("TUSIN.A_KEIHOUSBT_CD, ");
        bf.append     ("TUSIN.A_KEIHO_SIBT_CD, ");
        bf.append     ("TUSIN.A_KEIHO_SIST_CD, ");
        bf.append     ("TUSIN.A_TIDENMSK_FLG, ");
        bf.append     ("TUSIN.A_KEIHO_MSK_FLG, ");
        bf.append     ("KEIHO.A_KEIHOUSBT_NM ");
        bf.append ("FROM ");
        bf.append     ("E_TUSHIN TUSIN, ");
        bf.append    ("E_KEIHOUSBT KEIHO ");
        bf.append ("WHERE ");
        bf.append     ("TUSIN.A_TUSHIN_CD = " + TushinCdConstants.RGLT + " ");
        bf.append     ("AND ");
        bf.append     ("KEIHO.A_KEIHOUSBT_CD = TUSIN.A_KEIHOUSBT_CD ");
        return bf.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメータを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return 値が設定されたプリペアドステートメント
     * @throws SQLException SQL例外
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs SQL実行結果のResultSet
     * @return 取得した結果リスト
     * @throws SQLException SQL例外
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rsw = new ResultSetWrap(rs);
        List lst = new ArrayList();
        while (rsw.next()) {
            RECommAlarmInfoBO row = new RECommAlarmInfoBO();

            row.setKeihouCd(new KeihouCd(rsw.getInt("A_TUSHIN_CD")));         // 通信異常CD
            row.setKeihouNm(new KeihouNm(rsw.getString("A_TUSHIN_NM")));      // 通信異常名称
            row.setKeihouSbtCd(new KeihouSbtCd(rsw.getShort("A_KEIHOUSBT_CD")));      // 警報種別CD
            row.setKeihoSibtCd(new KeihoSibtCd(rsw.getByte("A_KEIHO_SIBT_CD")));     // 警報識別CD
            row.setKeihoSistCd(new KeihoSistCd(rsw.getByte("A_KEIHO_SIST_CD")));     // 警報識別詳細CD
            row.setTidenMskFlg(new TidenMskFlg(rsw.getByte("A_TIDENMSK_FLG")));      // 停電マスクフラグ
            row.setKeihoMskFlg(new KeihoMskFlg(rsw.getByte("A_KEIHO_MSK_FLG")));     // 警報マスクフラグ
            row.setKeihouSbtNm(new KeihouSbtNm(rsw.getString("A_KEIHOUSBT_NM")));   // 警報種別名称
            lst.add(row);
        }
        return lst;
    }

}

/*
 * $Log: CommTroubleInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
