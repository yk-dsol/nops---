package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipUtil;
// CWK2-0150 MA 修正開始
//import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel.WkdelBT;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel.WkdelMdbBC;
//CWK2-0150 MA 修正終了
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0110 FC 追加開始
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MsgSendReqMonitoringBC;
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MsgSendStartMonitoringBC;
//CWK2-0110 FC 追加終了
//CWK2-0273PT2 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MonitoringSerevrDetermineBC;
//CWK2-0273PT2 追加終了

/**
 * <p>[概 要] 定期取得データ反映処理のＭＤＢトランザクションコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/23 CWK2-0110 FC 対応。
 *            2006/07/11 CWK2-0273 PT2 対応。
 *            2006/08/09 CWK2-0074 FC2 対応。
 *            2006/08/09 CWK2-0080 FC2 対応。
 *            2006/08/09 CWK2-0271 PT2 対応。
 *            2006/09/15 CWK2-0150 MA 対応。
 *            2006/12/26 CWK2-0026S後 対応。
 *            2011/06/27 故障管理ID:0001205 対応。</p>
 * <p>Copyright(c) 2005, 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2006/05/23 広瀬 直之 CWK2-0110 FC 故障対応
 * @author 2006/07/11 広瀬 直之 CWK2-0273 PT2 故障対応
 * @author 2006/08/09 広瀬 直之 CWK2-0074 FC2 故障対応
 * @author 2006/08/09 広瀬 直之 CWK2-0080 FC2 故障対応
 * @author 2006/08/09 広瀬 直之 CWK2-0271 PT2 故障対応
 * @author 2006/09/15 鈴木 加奈 CWK2-0150 MA 故障対応
 * @author 2006/12/26 中村 哲也 CWK2-0026S後
 * @author 2011/06/27 方 頴慧 故障管理ID:0001205 対応
 */
public final class GetDataReflectMdbBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataReflectMdbBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataReflectMdbBT.class);

    /**
     * 実行機能名です。
     */
    // CWK2-0074FC2 修正開始
    //private static final String FUNCTION_NAME = "定期取得データ反映処理MDB機能";
    private static final String FUNCTION_NAME = "定期取得データ反映処理";
    // CWK2-0074FC2 修正終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataReflectMdbBT(BusinessComponentContext context) {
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

        // CWK2-0074FC2 修正開始
        //if (MHH.isDebug()) {
        //    MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        //}
        // CWK2-0074FC2 修正終了

        GetDataReflectMdbMessageBO req =
                    (GetDataReflectMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);


        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        String userId = req.getUserId();

        // CWK2-0074FC2 追加行
        EquipLogUtil.writeStartLog(FUNCTION_NAME, userId);

        try {
            DistrbGroupJudgeBO distrbBo = new DistrbGroupJudgeBO(req.getKinouCd());

            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                EquipLogUtil.writeConnTimeoutFatalLog(FUNCTION_NAME, userId);
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);
            context.put(DistrbGroupJudgeBO.PARAM_KEY, distrbBo);

            if (EquipUtil.isChangeGekijin(conn, req.getOpcSbtCd())) {
                // CWK2-0080FC2 修正開始
                //EquipLogUtil.writeGekijinErrorLog(FUNCTION_NAME, userId);
                EquipLogUtil.writeGekijinInfoLog(FUNCTION_NAME, userId);
                // CWK2-0080FC2 修正終了
                return;
            }

            if (distrbBo.isComReq()) {

                // 全国共通

                ComDataCreateMdbMessageBO comBo = new ComDataCreateMdbMessageBO();
                comBo.setSenderFunctionId(EquipConstants.FUNCTION_ID);
                comBo.setSenderFunctionName(FUNCTION_NAME);
                comBo.setUserId(req.getUserId());
                comBo.setOpcSbtCd(req.getOpcSbtCd());

                try {
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, comBo);
                    IBusinessComponent comBc = new ComDataCreateMdbBC(context);
                    comBc.action();

                    // コミット(全国共通)
                    conn.commit();

                } catch (BusinessComponentException e) {
                    if (conn != null) {
                        try {
                            conn.rollback();
                        } catch (SQLException es) {
                            throw new BusinessComponentException(es.getMessage(), es);
                        }
                    }
                    EquipLogUtil.writeFatalLog(FUNCTION_NAME, userId, e);
                    // CWK2-0026S後 追加開始
                    EquipLogUtil.writeComCreateErrorLogMsg(FUNCTION_NAME, userId, e);
                    // CWK2-0026S後 追加終了
                } catch (EscapeBusinessComponentException e) {
                    if (conn != null) {
                        try {
                            conn.rollback();
                        } catch (SQLException es) {
                            throw new BusinessComponentException(es.getMessage(), es);
                        }
                    }
                    // CWK2-0026S後 追加開始
                    EquipLogUtil.writeComCreateErrorLogMsg(FUNCTION_NAME, userId, e);
                    // CWK2-0026S後 追加終了
                    throw e;
                }

            // CWK2-0150 MA 追加行
            } else if (distrbBo.isEquipManageInfo()) {

                // 設備管理情報削除

                try {
                    IBusinessComponent wkDelBt = new WkdelMdbBC(context);
                    wkDelBt.action();

                    // コミット
                    conn.commit();

                } catch (BusinessComponentException e) {
                    if (conn != null) {
                        try {
                            conn.rollback();
                        } catch (SQLException es) {
                            throw new BusinessComponentException(es.getMessage(), es);
                        }
                    }
                    EquipLogUtil.writeFatalLog(FUNCTION_NAME, userId, e);
                } catch (EscapeBusinessComponentException e) {
                    if (conn != null) {
                        try {
                            conn.rollback();
                        } catch (SQLException es) {
                            throw new BusinessComponentException(es.getMessage(), es);
                        }
                    }
                    throw e;
                }

            // CWK2-0150 MA 追加行
            // 故障管理ID:0001205 追加開始
            } else if (distrbBo.isComAlarmBkDel()) {

                // B系共有警報削除
                try {
                    IBusinessComponent bkDelbc = new ComAlarmBkDelBC(context);
                    bkDelbc.action();

                    // コミット
                    conn.commit();

                } catch (BusinessComponentException e) {
                    if (conn != null) {
                        try {
                            conn.rollback();
                        } catch (SQLException es) {
                            throw new BusinessComponentException(es.getMessage(), es);
                        }
                    }
                    EquipLogUtil.writeFatalLog(FUNCTION_NAME, userId, e);
                } catch (EscapeBusinessComponentException e) {
                    if (conn != null) {
                        try {
                            conn.rollback();
                        } catch (SQLException es) {
                            throw new BusinessComponentException(es.getMessage(), es);
                        }
                    }
                    throw e;
                }

            // 故障管理ID:0001205 追加終了    
            } else {

                // 定期取得(営業毎に処理)

                IBusinessComponent gbc = new GetDataGetConditionBC(context);
                gbc.action();

                EEigyoBO eigyoBo = (EEigyoBO) context.get(EEigyoBO.PARAM_KEY);

                ArrayList eigyoCdList = (ArrayList) eigyoBo.getEigyoCdList();

                for (int i = 0; i < eigyoCdList.size(); i++) {
                    // 処理対象県域支店コードを取得してコンテキストに格納
                    eigyoBo.setEigyoCd(((Integer)eigyoCdList.get(i)).intValue());
                    context.put(EEigyoBO.PARAM_KEY, eigyoBo);
                    // CWK2-0273PT2 削除行
                    //String eigyoCd = Integer.toString(eigyoBo.getEigyoCd());

                    try {
                        // CWK2-0271PT2 削除開始
                        //if (distrbBo.isUntenTmBattNm()) {
                        //    // 前回抽出日時の取得
                        //    FixedTmInfo fixedInfoStart = getFixedTmInfoOnStart(eigyoCd);
                        //    req.setBeforeSelectTime(fixedInfoStart.getBeforeSelectTm());
                        //
                        //    if (MHH.isDebug()) {
                        //        MHH.debug("[定期取得日時情報--開始時]：[ " + fixedInfoStart.toString() + " ]");
                        //    }
                        //}
                        // CWK2-0271PT2 削除終了

                        // 定期取得
                        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                        IBusinessComponent rbc = new GetDataReflectEigyoCdMdbBC(context);
                        rbc.action();

                        // コミット(営業毎)
                        conn.commit();

                        if (distrbBo.isUntenTmBattNm()) {
                            // CWK2-0271PT2 削除開始
                            //// 前回抽出日時のキャッシュ
                            //FixedTmInfo fixedInfoEnd = getFixedTmInfoOnEnd(eigyoCd, req.getSysTime());
                            //
                            //if (MHH.isDebug()) {
                            //    MHH.debug("[定期取得日時情報--終了時]：[ " + fixedInfoEnd.toString() + " ]");
                            //}
                            // CWK2-0271PT2 削除終了

                            // CWK2-0110 FC 追加開始

                            if (context.get(DataReflectRequestBO.MESSAGE_ID.toString()) != null) {

                                // 電文送信依頼処理の呼出(電文蓄積)
                                IBusinessComponent sendBc = new MsgSendReqMonitoringBC(context);
                                sendBc.action();

                                // CWK2-0273PT2 追加開始

                                // 監視サーバ特定処理
                                IBusinessComponent monitoringSerevrDetermineBC =
                                    new MonitoringSerevrDetermineBC(context);
                                monitoringSerevrDetermineBC.action();

                                conn.commit();

                                // CWK2-0273PT2 追加終了

                                // データ反映依頼格納電文を監視サーバーに送信
                                IBusinessComponent sendMsgBc = new MsgSendStartMonitoringBC(context);
                                sendMsgBc.action();

                                // 共有オブジェクト格納オブジェクトクリア処理
                                context.put(DataReflectRequestBO.MESSAGE_ID.toString(), null);
                                context.put(MsgSendReqMonitoringBC.MSG_REQ_KEY, null);
                            }

                            // CWK2-0110 FC 追加終了

                        }

                    } catch (BusinessComponentException e) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException es) {
                                throw new BusinessComponentException(es.getMessage(), es);
                            }
                        }
                        EquipLogUtil.writeFatalLog(FUNCTION_NAME, userId, e);
                    } catch (EscapeBusinessComponentException e) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (SQLException es) {
                                throw new BusinessComponentException(es.getMessage(), es);
                            }
                        }
                        throw e;
                    }
                }
            }

            // コミット(スケジュール)
            conn.commit();

            // CWK2-0074FC2 修正開始
            //if (MHH.isDebug()) {
            //    MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            //}
            // CWK2-0074FC2 修正終了

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            // CWK2-0074FC2 追加行
            EquipLogUtil.writeEndLog(FUNCTION_NAME, userId);
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    EquipLogUtil.writeReleaseWarningLog(FUNCTION_NAME, userId, e);
                }
            }
        }
    }

    // CWK2-0271PT2 削除開始
    ///**
    // * <p>[概 要] 定期取得日時情報を取得します（処理開始時）。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 同じ県域支店コードを格納した定期取得日時情報がキャッシュされて
    // *            いない場合は新たに定期取得日時情報をキャッシュします。</p>
    // * @param eigyoCd 県域支店コード
    // * @return キャッシュされた定期取得日時情報
    // */
    //private FixedTmInfo getFixedTmInfoOnStart(String eigyoCd) {
    //
    //    // 県域支店コードを使用して共有メモリより定期取得日時情報を取得
    //    FixedTmInfoHolder holder = FixedTmInfoHolder.getInstance();
    //    FixedTmInfo fixedInfo = holder.get(eigyoCd);
    //
    //    // 定期取得日時情報（開始時）を設定する
    //    if (fixedInfo == null) {
    //        fixedInfo = new FixedTmInfo();
    //        fixedInfo.setEigyoCd(eigyoCd);
    //        fixedInfo.setFixedStartTm("0");
    //        fixedInfo.setBeforeSelectTm("0");
    //    }
    //
    //    // 定期取得日時情報（開始時）をキャッシュする
    //    holder.put(fixedInfo);
    //
    //    return fixedInfo;
    //}

    ///**
    // * <p>[概 要] 定期取得日時情報をキャッシュします（処理終了時）。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 同じ県域支店コードを格納した定期取得日時情報がすでにキャッシュ
    // *            されている場合はシステム日付を定期取得開始日時・前回抽出日時に上書きします。
    // *            同じ県域支店コードを格納した定期取得日時情報がキャッシュされて
    // *            いない場合は新たに定期取得日時情報をキャッシュします。</p>
    // * @param eigyoCd 県域支店コード
    // * @param sysTime システム日付
    // * @return キャッシュされた定期取得日時情報
    // */
    //private FixedTmInfo getFixedTmInfoOnEnd(String eigyoCd, String sysTime) {
    //
    //    // 県域支店コードを使用して共有メモリより定期取得日時情報を取得
    //    FixedTmInfoHolder holder = FixedTmInfoHolder.getInstance();
    //    FixedTmInfo fixedInfo = holder.get(eigyoCd);
    //
    //    // 定期取得日時情報（終了時）を設定する
    //    if (fixedInfo == null) {
    //        fixedInfo = new FixedTmInfo();
    //        fixedInfo.setEigyoCd(eigyoCd);
    //        fixedInfo.setFixedStartTm("0");
    //        fixedInfo.setBeforeSelectTm("0");
    //    } else {
    //        fixedInfo.setFixedStartTm(sysTime);
    //        fixedInfo.setBeforeSelectTm(sysTime);
    //    }
    //
    //    // 定期取得日時情報（終了時）をキャッシュする
    //    holder.put(fixedInfo);
    //
    //    return fixedInfo;
    //}
    // CWK2-0271PT2 削除終了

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
 * $Log: GetDataReflectMdbBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

