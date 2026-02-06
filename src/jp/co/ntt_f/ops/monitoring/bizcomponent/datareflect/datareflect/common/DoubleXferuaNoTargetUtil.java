package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置UA重複レコード検索用ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class DoubleXferuaNoTargetUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DoubleXferuaNoTargetUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一時的な情報転送装置UAです。
     */
    public static final int TEMP_XFERUA_NO = 99;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private DoubleXferuaNoTargetUtil() {
    }

    /**
     * SQL文です。
     */
    private static final String SQL =
        "SELECT "
        +     "OXF.ROWID "
        + "FROM "
        +     "E_CENTER_DIV CDV, "
        +     "E_XFER SXF, "
        +     "E_XFER OXF "
        + "WHERE "
        +     "SXF.A_XFER_ID = ? "
        +     "AND "
        +     "CDV.A_CENTER_DIV_ID = SXF.A_CENTER_DIV_ID "
        +     "AND "
        +     "CDV.A_CENTER_DIV_ID = OXF.A_CENTER_DIV_ID "
        +     "AND "
        +     "CDV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "SXF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "OXF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "SXF.A_XFERUA_NO = OXF.A_XFERUA_NO "
        +     "AND "
        +     "SXF.A_XFER_RID <> OXF.A_XFER_RID "
        +     "AND "
        +     "SXF.A_XFERUA_NO <> " + DoubleXferuaNoTargetUtil.TEMP_XFERUA_NO + " "
        +     "AND "
        +     "OXF.A_XFERUA_NO <> " + DoubleXferuaNoTargetUtil.TEMP_XFERUA_NO + " ";

    /**
     * <p>[概 要] 情報転送装置UAが重複対象の情報転送装置IDを取得するSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String getSQL() {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param index パラメータインデックス
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static void setParameter
                        (PreparedStatement ps, int index, IBusinessObject bo) throws SQLException {
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        ps.setString(++index, reqBo.getDataSatblId());
    }

}

/*
 * $Log: DoubleXferuaNoTargetUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
