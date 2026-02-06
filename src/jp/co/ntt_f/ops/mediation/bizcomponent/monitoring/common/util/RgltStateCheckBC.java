package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.RgltStateConstants;
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] 業務規制状態チェック機能クラスです。</p>
 * <p>[詳 細] 業務規制状態を検索するクラスです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 */
public final class RgltStateCheckBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltStateCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制状態チェック機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RgltStateCheckBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RgltStateCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException {

        try {

            // 業務規制状態チェックBOの取得
            RgltStateCheckBO rgltStatCkBo =
                    (RgltStateCheckBO)context.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);

            // 業務規制中以外をセット
            rgltStatCkBo.setRgltState(RgltStateConstants.OTHER);

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            ArrayList lst = new ArrayList();

            // 業務規制状態検索
            if (rgltStatCkBo.getProcessDiv() == RgltStateProcessDivConstants.RE) {
                // REの場合
                RERgltStateCheckSelectDAO reCkDao = new RERgltStateCheckSelectDAO();
                    lst = (ArrayList)reCkDao.select(conn, rgltStatCkBo);
            } else if (rgltStatCkBo.getProcessDiv() == RgltStateProcessDivConstants.UNIT) {
                // ユニットの場合
                UnitRgltStateCheckSelectDAO unitCkDao = new UnitRgltStateCheckSelectDAO();
                lst = (ArrayList)unitCkDao.select(conn, rgltStatCkBo);
            }
            // 取得結果をセット
            RgltStateCheckBO retBo = (RgltStateCheckBO) lst.get(0);
            rgltStatCkBo.setRgltState(retBo.getRgltState());
            // BOをコネクションにセット
            context.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltStatCkBo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: RgltStateCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
