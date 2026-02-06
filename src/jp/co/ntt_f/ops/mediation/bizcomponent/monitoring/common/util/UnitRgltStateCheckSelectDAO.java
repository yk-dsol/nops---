package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.RgltStateConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブルの業務規制状態を検索する永続化クラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル検索(キー:A_CENTER_DIV_ID,A_XFERUA_NO)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 */
public final class UnitRgltStateCheckSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitRgltStateCheckSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユニットデータ作成要求管理テーブル業務規制状態検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(UnitRgltStateCheckSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "UnitRgltStateCheckSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public UnitRgltStateCheckSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitRgltStateCheckSelectDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] サーバ管理情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return SELECT_SQL サーバ管理テーブル検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("DECODE(A_GYO_KISEI_STS, 1, 1, 0) A_GYO_KISEI_STS ");
        bf.append("FROM ");
        bf.append   ("E_DATA_SAKUSEI A, ");
        bf.append   ("E_XFERUNIT B ");
        bf.append("WHERE ");
        bf.append   ("A.A_DATA_SATBL_ID = B.A_XFER_ID ");
        bf.append   ("AND B.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append   ("AND A.A_DATA_SA_FLG = ").append(DataSaFlgConstants.IF_INSERT_UPDATE).append(" ");
        bf.append   ("AND B.A_CENTER_DIV_ID = ? ");
        bf.append   ("AND B.A_HOST_NM = ? ");
        return bf.toString();
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        RgltStateCheckBO rgltStatCkBO = (RgltStateCheckBO)newBo;
        newPs.setString(1, rgltStatCkBO.getCenterDivId());
        newPs.setString(2, rgltStatCkBO.getTushinHostNm());
        return newPs;

    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] サーバ管理情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＢＤアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {
        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(newRs);

        RgltStateCheckBO rgCkBo =  new RgltStateCheckBO();
        rgCkBo.setRgltState(RgltStateConstants.OTHER);

        if (newRs.next()) {
            rgCkBo.setRgltState(wrap.getIntNull("A_GYO_KISEI_STS"));
        }
        list.add(rgCkBo);
        return list;
    }
}

/*
 * $Log: UnitRgltStateCheckSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
