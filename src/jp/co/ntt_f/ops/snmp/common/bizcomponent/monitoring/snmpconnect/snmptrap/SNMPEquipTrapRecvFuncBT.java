package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-8 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ装置Ｔｒａｐ受信機能トランザクションです。</p>
 * <p>[詳 細] データベース接続の取得・解放とビジネスコンポーネントの起動を
     *            行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/30 III-V1-5-8 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 兼子 英明
 * @author 2017/06/30 陳 ろ III-V1-5-8 変更
 */
public class SNMPEquipTrapRecvFuncBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPEquipTrapRecvFuncBT.java,v 1.3 2017/07/10 01:06:21 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.SNMP_TRAP_NM;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPEquipTrapRecvFuncBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SNMPEquipTrapRecvFuncBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPEquipTrapRecvFuncBT(BusinessComponentContext context) {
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/30 III-V1-5-8 変更。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();

        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // III-V1-5-8 変更開始
        //DBConnection conn = null;
        DBConnection eastConn = null;
        DBConnection westConn = null;
        // III-V1-5-8 変更終了

        try {
            // データベース接続を取得します。
            // III-V1-5-8 変更開始
            //conn = dscProxy.getDBConnection(dscProxy.getPrimaryOpcSbtCd());
            eastConn = dscProxy.getDBConnection(dscProxy.getPrimaryOpcSbtCd());
            westConn = dscProxy.getDBConnection(dscProxy.getSecondaryOpcSbtCd());
            // III-V1-5-8 変更終了

            // III-V1-5-8 削除行
            //Integer opcSbtCd = new Integer(dscProxy.getPrimaryOpcSbtCd());
            String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);

            // III-V1-5-8 削除行
            //context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);
            context.put(IBusinessComponent.HOST_ADDRESS_KEY, hostAddress);

            // データベース接続の取得に失敗することはまずありえないのですが
            // 念のため、取得できたかどうかをチェックします。
            // III-V1-5-8 変更行
            //if (conn == null) {
            if (eastConn == null || westConn == null) {
                // データベース接続の取得に失敗した場合はログ出力を行い、
                // 業務処理を終了します。ログ出力を行っているので正常終了
                // しなければならない点に注意して下さい。
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            // III-V1-5-8 変更開始
            //context.put(DB_CONNECTION_KEY, conn);
            context.put(EAST_DB_CONNECTION_KEY, eastConn);
            context.put(WEST_DB_CONNECTION_KEY, westConn);
            // III-V1-5-8 変更終了

            // 業務処理を実行します。
            // 変数の型についてはサブクラスでなくインターフェースにするべきです。
            IBusinessComponent bc = new SNMPEquipTrapRecvFuncBC(context);
            bc.action();

            // III-V1-5-8 変更開始
            //conn.commit();
            //conn.close();
            //conn = null;
            eastConn.commit();
            westConn.commit();
            eastConn.close();
            westConn.close();
            eastConn = null;
            westConn = null;
            // III-V1-5-8 変更終了

            // III-V1-5-8 削除開始
            //// 激甚情報のBO作成
            //Integer gekijinFlg = (Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY);
            //if (gekijinFlg != null
                //&& gekijinFlg.intValue() == GekijinFlgConstants.SEVERE_OPERATION) {

                //conn = dscProxy.getDBConnection(dscProxy.getSecondaryOpcSbtCd());
                //opcSbtCd = new Integer(dscProxy.getSecondaryOpcSbtCd());
                //// データベース接続の取得に失敗することはまずありえないのですが
                //// 念のため、取得できたかどうかをチェックします。
                //if (conn == null) {
                    //// データベース接続の取得に失敗した場合はログ出力を行い、
                    //// 業務処理を終了します。ログ出力を行っているので正常終了
                    //// しなければならない点に注意して下さい。
                    //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    //logHelper.setExecutorName(getFunctionName());
                    //logHelper.setMessageId("LZ00112");
                    //logHelper.writeLog();
                    //return;
                //}
                //context.put(DB_CONNECTION_KEY, conn);
                //context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);
                //// 業務処理を実行します。
                //// 変数の型についてはサブクラスでなくインターフェースにするべきです。
                //bc = new SNMPBackupRETrapRecvFuncBC(context);
                //bc.action();

                //conn.commit();
                //conn.close();
                //conn = null;
            //}
            // III-V1-5-8 削除終了

        } catch (SQLException sqlEx) {
            // III-V1-5-8 変更開始
            //if (conn != null) {
                //try {
                    //conn.rollback();
                //} catch (SQLException rbEx) {
                    //throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            if (westConn != null) {
                try {
                    westConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-8 変更終了
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            // III-V1-5-8 変更開始
            //if (conn != null) {
                //try {
                    //conn.rollback();
                //} catch (SQLException rbEx) {
                    //throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            if (westConn != null) {
                try {
                    westConn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            // III-V1-5-8 変更終了
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            // III-V1-5-8 変更開始
            //if (conn != null) {
                //try {
                    //conn.rollback();
                //} catch (SQLException rbEx) {
                    //throw new EscapeBusinessComponentException();
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            if (westConn != null) {
                try {
                    westConn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            // III-V1-5-8 変更終了
            throw escEx;
        } finally {
            // III-V1-5-8 変更開始
            //if (conn != null) {
                //try {
                    //conn.close();
                //} catch (SQLException closeEx) {
                    //// リソースの解放に失敗した場合は警告ログを出力しなければ
                    //// ならない点に注意して下さい。
                    //// また、リソースの解放に失敗した場合のみ例外を上位にスロー
                    //// してはならない点にも注意して下さい。
                    //WarningLogHelper logHelper = new WarningLogHelper();
                    //logHelper.setExecutorName(getFunctionName());
                    //logHelper.setMessageId("LZ00110");
                    //logHelper.setException(closeEx);
                    //logHelper.writeLog();
                //}
            //}
            if (eastConn != null) {
                try {
                    eastConn.close();
                } catch (SQLException closeEx) {
                    // リソースの解放に失敗した場合は警告ログを出力しなければ
                    // ならない点に注意して下さい。
                    // また、リソースの解放に失敗した場合のみ例外を上位にスロー
                    // してはならない点にも注意して下さい。
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }
            if (westConn != null) {
                try {
                    westConn.close();
                } catch (SQLException closeEx) {
                    // リソースの解放に失敗した場合は警告ログを出力しなければ
                    // ならない点に注意して下さい。
                    // また、リソースの解放に失敗した場合のみ例外を上位にスロー
                    // してはならない点にも注意して下さい。
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }
            // III-V1-5-8 変更終了

            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }

    }

}

/*
 * $Log: SNMPEquipTrapRecvFuncBT.java,v $
 * Revision 1.3  2017/07/10 01:06:21  chin
 * III-V1-5-8変更 CDレビュー反映（利用されない東西OPC識別CDを削除する修正）
 *
 */
