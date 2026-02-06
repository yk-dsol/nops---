package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatsel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] スナップグループ管理の取得永続化データアクセスオブジェクトクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class SnapGroupManageGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnapGroupManageGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "スナップグループ管理取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SnapGroupManageGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SnapGroupManageGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A.A_SNAP_GID"
        + " ,A.A_SNAP_SBT"
        + " ,DECODE(B.A_CODE_PROP_NM , NULL , '？？' , B.A_CODE_PROP_NM)"
        + " ,DECODE(A.A_STR_NM , NULL , '－' , A.A_STR_NM)"
        + " ,DECODE(A.A_USER_NM , NULL , '－' , A.A_USER_NM)"
        + " ,TO_CHAR(A.A_KIROKU_MDT , 'YYYYMMDDHH24MISS')"
        + " ,A.A_DEL_TAISHO_FLG"
        + " FROM E_SNAP_G A ,E_MULTIPURP_CODE B";



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SnapGroupManageGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        SnapGroupManageSrchBO paramBO = (SnapGroupManageSrchBO) bo;
        StringBuffer sb = new StringBuffer(SQL);
        // ビルＩＤを設定
        sb.append(" WHERE ((A.A_BILL_ID = '");
        sb.append(paramBO.getBillId());
        sb.append("'");
        // スナップ種別を設定
        sb.append(" AND A.A_SNAP_SBT = '");
        sb.append(SnapSbtConstants.TEMP);
        sb.append("'");
        // 組織アカウントＩＤを設定
        sb.append(" AND A.A_STR_ID = '");
        sb.append(paramBO.getUserId());
        sb.append("')");
        // ビルＩＤを設定
        sb.append(" OR (A.A_BILL_ID = '");
        sb.append(paramBO.getBillId());
        sb.append("'");
        // スナップ種別を設定
        sb.append(" AND A.A_SNAP_SBT = '");
        sb.append(SnapSbtConstants.POWER_FAIL);
        sb.append("'))");
        // 汎用コードＩＤを設定
        sb.append(" AND B.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.SNAP_SBT);
        sb.append("'");
        // コード値
        sb.append(" AND B.A_CODE_PROP(+) = A.A_SNAP_SBT");
        // 有効開始日時
        sb.append(" AND B.A_YUKO_FROM_DT(+) <= SYSDATE");
        // 有効終了日時
        sb.append(" AND B.A_YUKO_END_DT(+) > SYSDATE");

        sb.append(" ORDER BY A.A_SNAP_SBT ,A.A_KIROKU_MDT");

        return sb.toString();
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

        ArrayList list = new ArrayList();
        if (rs != null) {
            int columnIndex;
            SnapGroupManageSrchRsltBO rec;
            while (rs.next()) {
                columnIndex = 1;
                rec = new SnapGroupManageSrchRsltBO();

                // スナップグループ管理ＩＤを設定
                rec.setSnapGId(rs.getBigDecimal(columnIndex));
                columnIndex++;
                // スナップ種別を設定
                rec.setSnapSbt(rs.getString(columnIndex));
                columnIndex++;
                // コード名称を設定
                rec.setCodePropNm(rs.getString(columnIndex));
                columnIndex++;
                // 組織アカウント名称を設定
                rec.setStrNm(rs.getString(columnIndex));
                columnIndex++;
                // ユーザ名称を設定
                rec.setUserNm(rs.getString(columnIndex));
                columnIndex++;
                // 記録日時を設定
                rec.setKirokuMdt(rs.getString(columnIndex));
                columnIndex++;
                // 削除対象フラグを設定
                rec.setDelTaishoFlg(rs.getBigDecimal(columnIndex));
                columnIndex++;

                list.add(rec);
            }
        }
        return list;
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

        return ps;
    }

}

/*
 * $Log: SnapGroupManageGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */