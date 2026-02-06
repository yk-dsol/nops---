package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 発生中警報スナップ登録永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class UdgenAlarmSnapEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmSnapEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報スナップ登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "UdgenAlarmSnapEntryDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + " INTO E_KEIHO_SNAP"
                    + " ("
                    + "A_SNAP_GID"
                    + ", A_KEIHO_ID"
                    + ", A_KHATU_DT"
                    + ", A_BILL_ID"
                    + ", A_BLRANK_CD"
                    + ", A_FLOOR_CD"
                    + ", A_FLOOR_NM"
                    + ", A_XFER_ID"
                    + ", A_SOTI_ID"
                    + ", A_KEIHOU_CD"
                    + ", A_KEIHOU_NM"
                    + ", A_KEIHOUSBT_CD"
                    + ", A_KEIHOUSBT_NM"
                    + ", A_TIKITANSISBT_CD"
                    + ", A_KEIHODT_SBT"
                    + ", A_KEIHO_SIBT_CD"
                    + ", A_KEIHO_SIST_CD"
                    + ", A_TAIOUBUNRUI_CD"
                    + ", A_TAIOUBUNRUI_NM"
                    + ", A_MB_FLG"
                    + ", A_TIDENMSK_FLG"
                    + ", A_TIDENMSKC_FLG"
                    + ", A_KEIHO_MSK_FLG"
                    + ", A_KEIHO_MSKC_FLG"
                    + ", A_SINSETU_FLG"
                    + ", A_ENSIKEN_FLG"
                    + ", A_TUSHINC_FLG"
                    + ", A_HOUDEN_FLG"
                    + ", A_KYOYU_FLG"
                    + ", A_SHINDAN_G"
                    + ", A_KEISOKU_GID"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ")"
                    + " SELECT"
                    + " ?"
                    + ", KE.A_KEIHO_ID"
                    + ", KE.A_KHATU_DT"
                    + ", KE.A_BILL_ID"
                    + ", KE.A_BLRANK_CD"
                    + ", KE.A_FLOOR_CD"
                    + ", KE.A_FLOOR_NM"
                    + ", KE.A_XFER_ID"
                    + ", KE.A_SOTI_ID"
                    + ", KE.A_KEIHOU_CD"
                    + ", KE.A_KEIHOU_NM"
                    + ", KE.A_KEIHOUSBT_CD"
                    + ", KE.A_KEIHOUSBT_NM"
                    + ", KE.A_TIKITANSISBT_CD"
                    + ", KE.A_KEIHODT_SBT"
                    + ", KE.A_KEIHO_SIBT_CD"
                    + ", KE.A_KEIHO_SIST_CD"
                    + ", KE.A_TAIOUBUNRUI_CD"
                    + ", KE.A_TAIOUBUNRUI_NM"
                    + ", KE.A_MB_FLG"
                    + ", KE.A_TIDENMSK_FLG"
                    + ", KE.A_TIDENMSKC_FLG"
                    + ", KE.A_KEIHO_MSK_FLG"
                    + ", KE.A_KEIHO_MSKC_FLG"
                    + ", KE.A_SINSETU_FLG"
                    + ", KE.A_ENSIKEN_FLG"
                    + ", KE.A_TUSHINC_FLG"
                    + ", KE.A_HOUDEN_FLG"
                    + ", KE.A_KYOYU_FLG"
                    + ", KE.A_SHINDAN_G"
                    + ", KE.A_KEISOKU_GID"
                    + ", SYSDATE"
                    + ", ?"
                    + " FROM"
                    + " E_KEIHO KE"
                    + " WHERE"
                    + " KE.A_BILL_ID = ?"
                    + " AND"
                    + " KE.A_KEIHOUSBT_CD != ?"
                    + " AND"
                    + " NOT(KE.A_KEIHOUSBT_CD = ? AND KE.A_KEIHO_SIST_CD = ?)"
                    + " AND"
                    + " KE.A_TIDENMSKC_FLG != ?"
                    + " AND"
                    + " KE.A_HOUDEN_FLG != ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public UdgenAlarmSnapEntryDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        SnapEntryReqBO paramBo = (SnapEntryReqBO) bo;
        int index = 0;
        ps.setLong(++index, paramBo.getSnapGid());
        ps.setString(++index, paramBo.getKojinUserId());
        ps.setString(++index, paramBo.getBillId());
        ps.setInt(++index, KeihouSbtCdConstants.RE_TESTING);
        ps.setInt(++index, KeihouSbtCdConstants.COMM_TROUBLE);
        ps.setInt(++index, KeihoSistCdConstants.BIZ_RGLT);
        ps.setInt(++index, TidenMskcFlgConstants.BEFORE_JUDGE);
        ps.setInt(++index, HoudenFlgConstants.BEFORE_JUDGE);
        return ps;
    }
}
/*
 * $Log: UdgenAlarmSnapEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */