package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GyoKiseiStsConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブルの業務規制状態を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/4/10 CW22-0156 SIバグ修正</P>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 * @author 2007/4/10 山田 直樹 CW22-0156 SIバグ修正
 */

public class RegulationStateUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegulationStateUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理の業務規制状態更新機能";

    /**
     * SELECT 文のヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "RegulationStateUpdateDAO");

    /**
     * UPDATE 文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "RegulationStateUpdateDAO");

    /**
     * SELECT 文です。
     */
    private static final String SQL_SEL
        = "SELECT "
        + HINT_SEL + " "
        + "A_DATA_SA_ID "
        + "FROM E_DATA_SAKUSEI "
        + "WHERE "
        + "A_DATA_SATBL_ID = ? "
        + "AND A_DATA_SA_FLG = " + DataSaFlgConstants.IF_INSERT_UPDATE
        + " AND A_DATA_SASBT_CD = " + DataSasbtCdConstants.RE_EN
		//CW22-0156 SI追加行
        + " AND A_DATA_SA_STS < " + DataSaStsConstants.NORMAL_END
        + " FOR UPDATE NOWAIT";

    /**
     * UPDATE 文です。
     */
    private static final String SQL_UPD
        = "UPDATE "
        + HINT_UPD + " "
        + "E_DATA_SAKUSEI "
        + "SET "
        + "A_GYO_KISEI_STS = " + GyoKiseiStsConstants.FLAG_ON + ","
        + " A_REC_TIMESTAMP = SYSDATE, "
        + "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "'"
        + " WHERE "
        + "A_DATA_SATBL_ID = ? "
        + "AND A_DATA_SA_FLG = " + DataSaFlgConstants.IF_INSERT_UPDATE
        + " AND A_DATA_SASBT_CD = " + DataSasbtCdConstants.RE_EN
        //CW22-0156 SI追加行
        + " AND A_DATA_SA_STS < " + DataSaStsConstants.NORMAL_END;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザーＩＤ
     */
    public RegulationStateUpdateDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);


    }

    /**
     * <p>[概 要] 実行するテーブルロック用の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return SQL_SEL;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL_UPD;
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        ps.setString(1, reqBo.getDataSatblId());
        return ps;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        ps.setString(1, reqBo.getDataSatblId());
        return ps;
    }

}

/*
 * $Log: RegulationStateUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
