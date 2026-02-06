package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkInsertDAO;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;

/**
 * <p>[概 要] 配信サーバ・接続管理へ、端末を登録します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 戸谷 孝太郎
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 * @see AbstractDblinkInsertDAO
 */
//III-V1-5-1 修正行
//public final class InsertDelyTermDAO extends AbstractInsertDAO {
public final class InsertDelyTermDAO extends AbstractDblinkInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertDelyTermDAO.java,v 1.4 2017/06/29 02:19:48 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信接続管理登録処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertDelyTermDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        // III-V1-5-1 追加行
        PublishingConnectReqBO param = (PublishingConnectReqBO) bo;

        sb.append("INSERT ");
        sb.append(DBUtil.createInsHint("", "InsertDelyTermDAO"));

        sb.append("INTO ");
        // III-V1-5-1 修正開始
        //sb.append("E_DELY_TERM ");
        //sb.append("SELECT ");
        //sb.append("(A_DELY_TERM_ID_SEQ.NEXTVAL), ");
        sb.append("E_DELY_TERM");
        // 逆側を更新したい場合、reverseOpcAccessFlgをtrueに設定
        if (param.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }
        sb.append(" SELECT ");
        if (param.getReverseOpcAccessFlg()) {
            sb.append("(A_DELY_TERM_ID_SEQ.NEXTVAL" + getDblinkName() + "), ");
        } else {
            sb.append("(A_DELY_TERM_ID_SEQ.NEXTVAL), "); 
        }
        // III-V1-5-1 修正終了
        sb.append("?, ");
        sb.append("S.A_SERVERM_ID, ");
        sb.append("?, ");
        sb.append("SYSDATE, ");
        sb.append("? ");

        sb.append("FROM ");
        sb.append("E_SERVER S ");

        sb.append("WHERE ");
        sb.append("S.A_IP_ADDRESS = ? AND ");
        sb.append("S.A_SERVER_SBT = ? ");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        PublishingConnectReqBO param = (PublishingConnectReqBO)ibo;

        int index = 1;

        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getSenderIpAddress());
        ps.setString(index++, param.getPersonalUserId());
        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setString(index++, ServerSbtConstants.PUBLISHING);

        return ps;
    }
}

/*
 * $Log: InsertDelyTermDAO.java,v $
 * Revision 1.4  2017/06/29 02:19:48  t.tagashira
 * UT故障一覧_002の対応
 *
 */