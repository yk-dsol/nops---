package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 東西OPC識別コード取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 */
public final class GekijinSelectBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GekijinSelectBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(GekijinSelectBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西OPC識別コード取得機能(通常監視用)";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GekijinSelectBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        EwOpcBO req = (EwOpcBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        EwOpcBO rtn = null;
        try {
            if (MHH.isDebug()) {
                MHH.debug("東西識別コード：" + req.getOpcSbtCd());
            }

            // 激甚状態を取得する。。
            ISelectDataAccessObject dao = new GekijinSelectDAO(null);
            Collection lst = dao.select(conn, req);
            EwOpcBO res = null;
            for (Iterator ite = lst.iterator(); ite.hasNext();) {
                res = (EwOpcBO) ite.next();
            }

            if (res == null) {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：該当データ無し");
                }
                rtn = new EwOpcBO();
                rtn.setEwOpcNoRecord(true);
            } else if (res.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION) {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：通常運用");
                }
                rtn = new EwOpcBO();
                rtn.setOpcSbtCd(req.getOpcSbtCd());
                rtn.setGekijinFlg(res.getGekijinFlg());
            } else if (res.getGekijinFlg() == GekijinFlgConstants.SEVERE_OPERATION) {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：激甚運用中");
                }

                DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

                // 装置を検索(プライマリ)
                EwOpcBO sotiBo = new EwOpcBO();
                sotiBo.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
                sotiBo.setSotiId(req.getSotiId());

                SotiSelectDAO sotiDAO = new SotiSelectDAO(null);
                Collection col = sotiDAO.select(conn, sotiBo);

                // データが存在したかどうか
                if (col.size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("プライマリスキーマにデータが存在");
                    }

                    rtn = new EwOpcBO();
                    rtn.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
                    rtn.setGekijinFlg(res.getGekijinFlg());

                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("プライマリスキーマにデータ無し");
                    }

                    // 装置を再検索(セカンダリ)
                    EwOpcBO reSotiBo = new EwOpcBO();
                    reSotiBo.setOpcSbtCd(dscProxy.getSecondaryOpcSbtCd());
                    reSotiBo.setSotiId(req.getSotiId());

                    Collection reCol = sotiDAO.select(conn, reSotiBo);
                    if (reCol.size() > 0) {
                        if (MHH.isDebug()) {
                            MHH.debug("セカンダリスキーマにデータが存在");
                        }

                        rtn = new EwOpcBO();
                        rtn.setOpcSbtCd(dscProxy.getSecondaryOpcSbtCd());
                        rtn.setGekijinFlg(res.getGekijinFlg());
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("セカンダリスキーマにもデータ無し");
                        }
                        rtn = new EwOpcBO();
                        rtn.setSotiNoRecord(true);
                        rtn.setGekijinFlg(res.getGekijinFlg());
                    }
                }
            } else if (res.getGekijinFlg() == GekijinFlgConstants.CHANGE_RECEIPT) {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：切り替え・引き取り中");
                }
                rtn = new EwOpcBO();
                rtn.setOpcSbtCd(req.getOpcSbtCd());
                rtn.setGekijinFlg(res.getGekijinFlg());

            } else if (res.getGekijinFlg() == GekijinFlgConstants.CHANGE_DELIVERY) {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：切り替え・引き渡し中");
                }
                rtn = new EwOpcBO();
                rtn.setOpcSbtCd(req.getOpcSbtCd());
                rtn.setGekijinFlg(res.getGekijinFlg());

            } else if (res.getGekijinFlg() == GekijinFlgConstants.RETURN_DELIVERY) {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：切り戻し・引き渡し中");
                }
                rtn = new EwOpcBO();
                rtn.setOpcSbtCd(req.getOpcSbtCd());
                rtn.setGekijinFlg(res.getGekijinFlg());

            } else if (res.getGekijinFlg() == GekijinFlgConstants.RETURN_RECEIPT) {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：切り戻し・引き取り中");
                }
                rtn = new EwOpcBO();
                rtn.setOpcSbtCd(req.getOpcSbtCd());
                rtn.setGekijinFlg(res.getGekijinFlg());

            } else {
                if (MHH.isDebug()) {
                    MHH.debug("激甚状態：通常・激甚以外");
                }
                return;
            }

            context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, rtn);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
        }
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
}

/*
 * $Log: GekijinSelectBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
