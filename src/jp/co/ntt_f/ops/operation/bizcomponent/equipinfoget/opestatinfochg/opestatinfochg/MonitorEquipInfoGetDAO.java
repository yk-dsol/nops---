package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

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
 * <p>[概 要] 監視装置情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/7/18 CWK2-0025 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/7/18 野崎 啓史 CWK2-0025 PT3 故障対応
 */
public class MonitorEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "監視装置情報取得";

    /**
     * メッセージハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorEquipInfoGetDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MonitorEquipInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    + " SOTI.A_SERIAL_CH_NO, SOTI.A_XFER_ID, SOTI.A_SOTI_IF_CD"
                    + ", XFER.A_CENTER_DIV_ID, XFER.A_XFERUA_NO"
                    // CWK2-0025PT3 追加開始
                    + ", SKNG.A_EXCL_FLG"
                    // CWK2-0025PT3 追加終了
                    + " FROM E_SOTI SOTI, E_XFER XFER"
                    // CWK2-0025PT3 追加開始
                    + ", E_SIKENGROUP SKNG"
                    // CWK2-0025PT3 追加終了
                    + " WHERE SOTI.A_SOTI_ID = ?"
                    // CWK2-0025PT3 追加開始
                    + " AND SKNG.A_SIKENGRP_CD (+) = SOTI.A_SIKENGRP_CD"
                    // CWK2-0025PT3 追加終了
                    + " AND XFER.A_XFER_ID (+) = SOTI.A_XFER_ID"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " AND XFER.A_GENYOU_FLG (+) = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MonitorEquipInfoGetDAO(String newUserId) {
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
        return SELECT_SQL;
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
        int index = 0;
        MonitorEquipInfoGetBO paramBo = (MonitorEquipInfoGetBO) bo;
        ps.setString(++index, paramBo.getSotiId());
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        while (rs.next()) {
            MonitorEquipInfoGetBO row = new MonitorEquipInfoGetBO();
            row.setSerialChNo(rsWrap.getIntNull("A_SERIAL_CH_NO"));
            row.setXferId(rs.getString("A_XFER_ID"));
            row.setSotiIfCd(rsWrap.getIntNull("A_SOTI_IF_CD"));
            row.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
            row.setXferuaNo(rsWrap.getIntNull("A_XFERUA_NO"));
            // CWK2-0025PT3 追加開始
            row.setExclFlg(rsWrap.getIntNull("A_EXCL_FLG"));
            // CWK2-0025PT3 追加終了
            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: MonitorEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
