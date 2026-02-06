package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
/**
 * <p>[概 要] 情報転送装置状態管理En更新クラスです。</p>
 * <p>[詳 細] ＭＵＲＥ通信状態判定ＣＤ、ＲＥ通信状態判定ＣＤを「規制中」に
 *            更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class XferPosRegulationUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferPosRegulationUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置状態管理En更新処理（規制中）";

    /**
     * UPDATE 文のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "XferPosRegulationUpdateDAO");

    /**
     * UPDATE 文です。
     */
    private static final String SQL_UPD =
        "UPDATE "
        + HINT
        +   " E_XFER_POS "
        + "SET "
        +   "A_MURE_TUSHIN_CD = " + MureTushinCdConstants.CONNECTED + ", "
        +   "A_RE_TUSHIN_CD = " + ReTushinCdConstants.REGULATION + ", "
        +   "A_REC_TIMESTAMP = SYSDATE, "
        +   "A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' "
        + "WHERE "
        +   "A_XFER_ID = ? AND "
        +   "A_RE_TUSHIN_CD != " + ReTushinCdConstants.REGULATION;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     */
    public XferPosRegulationUpdateDAO(String userId) {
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
        return SQL_UPD;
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

        ps.setString(1, reqBo.getDataSatblId());   // データ作成対象ＩＤ
        return ps;
    }
}

/*
 * $Log: XferPosRegulationUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */