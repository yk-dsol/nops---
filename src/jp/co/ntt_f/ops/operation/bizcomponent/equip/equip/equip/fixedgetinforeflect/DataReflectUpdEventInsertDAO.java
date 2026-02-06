package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映更新イベントテーブル登録する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/23 広瀬 直之 初版
 */
public class DataReflectUpdEventInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectUpdEventInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectUpdEventInsertDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映更新イベントテーブル登録";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createInsHint("", "DataReflectUpdEventInsertDAO");

    /**
     * 登録用のSQL文です。
     */
    private static final String SQL =
        "INSERT "
        + HINT + " "
        + "INTO "
        + "E_DATA_SA_EVENT "
        + "( "
        +     "A_DATA_SA_EVENT_ID, "    // データ反映更新イベントID
        +     "A_DATA_SAKUSEI_ID, "     // データ作成要求管理ID
        +     "A_DATA_SA_ID, "          // データ作成要求ID
        +     "A_KANSI_IRAI_ID, "       // 監視依頼ID
        +     "A_DATA_SASBT_CD, "       // データ作成識別CD
        +     "A_DATA_SATBL_ID, "       // データ作成対象ID
        +     "A_REC_TIMESTAMP, "       // レコード更新日時
        +     "A_REC_UPDATE_ID "        // レコード更新者
        + ") VALUES ( "
        +     "A_DATA_SA_EVENT_ID_SEQ.NEXTVAL, "
        +     "?, "
        +     "?, "
        +     "?, "
        +     "?, "
        +     "?, "
        +     "SYSDATE, "
        +     "? "
        + ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public DataReflectUpdEventInsertDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        DataReflectUpdEventInsertBO paramBO = (DataReflectUpdEventInsertBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getDataSakuseiId());
        ps.setLong(++index, paramBO.getDataSaId());
        ps.setLong(++index, paramBO.getKansiIraiId());
        ps.setInt(++index, paramBO.getDataSasbtCd());
        ps.setString(++index, paramBO.getDataSatblId());
        ps.setString(++index, paramBO.getRecUpdateId());

        return ps;
    }
}

/*
 * $Log: DataReflectUpdEventInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
