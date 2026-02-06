package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 通信異常設定対象情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class CommTrblSetupTargetInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblSetupTargetInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "通信異常設定対象情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "CommTrblSetupTargetInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CommTrblSetupTargetInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " B.A_SOTI_IF_CD"                 // 設備Ｉ／Ｆ種別
        + ", B.A_SOTI_ID"                   // 監視装置ID
        + ", C.A_SEIGYO_GID"                // 制御依頼グループＩＤ
        + ", C.A_SEIGYO_MDT"                // 制御依頼日時
        + ", C.A_MACS_SEIGYOS_ID"           // MACS空調遠隔制御設定ID
        + ", C.A_CONTL_KBN"                 // 制御区分
        + ", C.A_ZONE_NO"                   // ゾーン番号
        + ", D.A_ONDG_ID"                   // 温度グループID
        + ", E.A_ONDO_SET"                  // 温度設定値
        + " FROM"
        + " E_XFER A"                       // 情報転送装置
        + ", E_SOTI B"                      // 監視装置
        + ", E_SEIGYO_REQ C"                // 制御依頼
        + ", E_REQUEST D"                   // 要求管理
        + ", E_MACS_REMCONTL_S E"           // MACS空調遠隔制御設定
        + " WHERE"
        + " A.A_CENTER_DIV_ID = ?"
        + " AND"
        + " A.A_GENYOU_FLG = ?"
        + " AND"
        + " B.A_XFER_ID = A.A_XFER_ID"
        + " AND"
        + " B.A_GENYOU_FLG = ?"
        + " AND"
        + " C.A_SOTI_ID = B.A_SOTI_ID"
        + " AND"
        + " ( C.A_CONTL_KBN = ?"
        + " OR"
        + " C.A_CONTL_KBN = ? )"
        + " AND"
        + " C.A_IRAI_STS_CD = ?"
        + " AND"
        + " D.A_YOUKYUK_ID = C.A_YOUKYUK_ID"
        + " AND"
        + " E.A_MACS_SEIGYOS_ID(+) = C.A_MACS_SEIGYOS_ID"
        + " ORDER BY A_SEIGYO_MDT";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CommTrblSetupTargetInfoGetDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        CommTrblSetupTargetInfoGetBO paramBO = (CommTrblSetupTargetInfoGetBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getCenterDivId());      // センタ接続装置ＩＤ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(++index, ContlKbnCdConstants.TEMPT_GET);    // 温度取得
        ps.setInt(++index, ContlKbnCdConstants.TEMPT_CHANGE); // 温度変更
        ps.setInt(++index, IraiStsCdConstants.REQUEST);       // 制御中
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

        ArrayList lst = new ArrayList();
        while (rs.next()) {
            CommTrblSetupTargetInfoGetBO record = new CommTrblSetupTargetInfoGetBO();
            record.setSotiIfCd(rs.getInt("A_SOTI_IF_CD"));
            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setSeigyoGid(rs.getLong("A_SEIGYO_GID"));
            record.setSeigyoMdt(rs.getString("A_SEIGYO_MDT"));
            record.setMacsSeigyosId(rs.getLong("A_MACS_SEIGYOS_ID"));
            record.setContlKbn(rs.getInt("A_CONTL_KBN"));
            record.setZoneNo(rs.getString("A_ZONE_NO"));
            record.setOndgId(rs.getLong("A_ONDG_ID"));
            record.setOndoSet(rs.getString("A_ONDO_SET"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: CommTrblSetupTargetInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
