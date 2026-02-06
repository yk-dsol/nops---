package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報内容名称編集処理クラスです。</p>
 * <p>[詳 細] 受信した電文・警報名称の編集処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/14 CWK2-0121 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/04/14 伴 宏瑛 CWK2-0121 SI4 バグ修正
 */
final class AlarmNameEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmNameEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報名称編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmNameEditBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmNameEditBC(BusinessComponentContext context) {
        super (context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        String multcodeId;
        String codeProp;
        String codeProp1;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 警報情報を受取ります。
        AbstractEditAlarmInfoGroup recvAlarmInfoBO
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // コネクションの取得を行います。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {
            KeihoSibtCd keihoSibiCd = recvAlarmInfoBO.getAlarmInfoGroup().getKeihoSibtCd();
            if (keihoSibiCd.isMeasThrhld() || keihoSibiCd.isTimeThrhld() || keihoSibiCd.isMacro()) {
            // 警報識別ＣＤが計測しきい値・時間しきい値・マクロ警報の場合の処理です。

                if (keihoSibiCd.isMacro()) {
                // 警報識別ＣＤがマクロ警報の場合の処理です。
                    multcodeId = MultipurpCodeManager.ALARM_SBT;
                    codeProp = String.valueOf(recvAlarmInfoBO.getAlarmInfoGroup().getKeihoSibtCd().getValue());
                    // CWK2-0121 SI4 追加開始
                    // 汎用コードマスタテーブルの検索を行います。
                    codeProp1 = MultipurpCodeManager.getMultipurpCode(conn,
                                                                      multcodeId,
                                                                      codeProp,
                                                                      MultipurpCodeManager.CODE_PROP1);
                    // CWK2-0121 SI4 追加終了
                } else {
                // 警報識別ＣＤが計測しきい値・時間しきい値の場合の処理です。
                    multcodeId = MultipurpCodeManager.ALARM_SBT_DETAIL;
                    codeProp = String.valueOf(recvAlarmInfoBO.getAlarmInfoGroup().getKeihoSistCd().getValue());
                    // CWK2-0121 SI4 追加開始
                    // 汎用コードマスタテーブルの検索を行います。
                    codeProp1 = MultipurpCodeManager.getMultipurpCode(conn,
                                                                      multcodeId,
                                                                      codeProp,
                                                                      MultipurpCodeManager.CODE_PROP3);
                    // CWK2-0121 SI4 追加終了
                }

                // CWK2-0121 SI4 削除開始
                //// 汎用コードマスタテーブルの検索を行います。
                //codeProp1 = MultipurpCodeManager.getMultipurpCode(conn,
                //                                                  multcodeId,
                //                                                  codeProp,
                //                                                  MultipurpCodeManager.CODE_PROP1);
                // CWK2-0121 SI4 削除終了

                // 編集済み警報内容名称に取得した名称を付加するを設定する。
                recvAlarmInfoBO.setEditKeihouNm(recvAlarmInfoBO.getAlarmInfoGroup().getKeihouNm() + codeProp1);
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "| [ 編集 ] 警報名称 = '" + recvAlarmInfoBO.getEditKeihouNm() + "' ");
                }
            } else {
            // 上記条件以外の場合です。

                // 編集済み警報内容名称に警報内容名称を設定する。
                recvAlarmInfoBO.setEditKeihouNm(recvAlarmInfoBO.getAlarmInfoGroup().getKeihouNm().getValue());
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "| [未編集] 警報名称 = '" + recvAlarmInfoBO.getEditKeihouNm() + "' ");
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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
 * $Log: AlarmNameEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
