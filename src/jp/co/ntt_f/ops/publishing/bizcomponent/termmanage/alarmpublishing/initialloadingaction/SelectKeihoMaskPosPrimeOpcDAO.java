package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskSetupFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自OPC内警報マスク設定検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractSelectDAO
 */
public final class SelectKeihoMaskPosPrimeOpcDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihoMaskPosPrimeOpcDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内警報マスク設定検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectKeihoMaskPosPrimeOpcDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKeihoMaskPosPrimeOpcDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeihoMaskPosPrimeOpcDAO(String newUserId) {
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

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("POS.A_SOTI_ID, ");
        sb.append("SOTI.A_SISNKAI_CD, ");
        sb.append("SOTI.A_SINSETU_FLG ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI_POS_MNG POS, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI ");

        sb.append("WHERE ");
        sb.append("POS.A_BILL_ID = ? AND ");
        sb.append("POS.A_KEIHO_MASK_POS_FLG = " + KeihoMskPosFlgConstants.FLG_MSK + " AND ");
        sb.append("POS.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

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

        while (rs.next()) {

            StatChgBO row = new StatChgBO();

            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.START);

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectKeihoMaskPosPrimeOpcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */