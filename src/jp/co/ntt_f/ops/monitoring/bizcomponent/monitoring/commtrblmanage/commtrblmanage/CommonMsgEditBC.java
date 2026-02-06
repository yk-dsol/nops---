package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共通電文編集処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class CommonMsgEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonMsgEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通電文編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CommonMsgEditBC.class);

    /**
     * 警報ＩＤを採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME_SET = "A_KEIHO_ID_SEQ";

     /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommonMsgEditBC(BusinessComponentContext context) {
        super(context);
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // テーブルデータの取得
        CommTrblAlarmGetBO commTrblAlarmGetBO
            = (CommTrblAlarmGetBO)context.get(CommTrblAlarmGetBO.COMM_TRBL_ALARM_MSG_KEY);

        // 警報情報電文の取得します。
        AbstractEditAlarmInfoGroup editAlarmInfoGroup
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // 警報情報電文の取得します。
        AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

        // 電文の不整合チェック
        if (!chkParam(alarmInfoGroup)) {
            writeMsgValidLog();
            throw new EscapeBusinessComponentException();
        }

        // 発生・復旧フラグチェック
        // エラーの場合
        if (!chkHeHuFlg(alarmInfoGroup, commTrblAlarmGetBO)) {
           // 編集用警報情報（発生復旧フラグの値を"なし"とする）
           editAlarmInfoGroup.setHanteiHeHuFlg(NullValueConstants.INT_NULL);
        // 正常の場合
        } else {
            // 編集用警報情報の編集
            setMagEdit(alarmInfoGroup, editAlarmInfoGroup, commTrblAlarmGetBO, conn);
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

    /**
     * <p>[概 要] 電文の整合性チェック。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoGroup 警報情報電文
     * @return 結果
     */
    public boolean chkParam(AbstractAlarmInfoGroup alarmInfoGroup) {

        // 通信異常情報の場合
        if (alarmInfoGroup.getKeihodtSbt().isChg()) {
            // 発生・復旧フラグが、なしの場合
            if (alarmInfoGroup.getHeHuFlg().isNull()) {
                return false;
            }
            // 基盤異常で発生・復旧フラグが復旧の場合
            if (alarmInfoGroup.getMsgKind().isSubstrtTrbl() && alarmInfoGroup.getHeHuFlg().isRest()) {
                return false;
            }
        // 初期情報の場合
        } else if (alarmInfoGroup.getKeihodtSbt().isInit()) {
            // 発生・復旧フラグが、復旧の場合
            if (alarmInfoGroup.getHeHuFlg().isRest()) {
                return false;
            }
        // それ以外の場合
        } else {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 発生・復旧フラグチェック。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoGroup 警報情報電文
     * @param commTrblAlarmGetBO テーブルデータ
     * @return 結果
     */
    public boolean chkHeHuFlg(AbstractAlarmInfoGroup alarmInfoGroup,
            CommTrblAlarmGetBO commTrblAlarmGetBO) {

        // 通信異常情報の場合
        if (alarmInfoGroup.getKeihodtSbt().isChg()) {
            // マスクなし（ＭＵＲＥ・基盤異常）
            if (alarmInfoGroup.getMsgKind().isMureComm() || alarmInfoGroup.getMsgKind().isSubstrtTrbl()) {
                // 電文の発生復旧フラグが、発生の場合
                if (alarmInfoGroup.getHeHuFlg().isGen()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return false;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return true;
                    }
                // 電文の発生復旧フラグが、復旧の場合
                } else if (alarmInfoGroup.getHeHuFlg().isRest()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return true;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return false;
                    }
                }
            // マスクあり（それ以外）
            } else {
                // 電文の発生復旧フラグが、発生の場合
                if (alarmInfoGroup.getHeHuFlg().isGen()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return false;
                    // テーブルの発生復旧フラグが、マスク中の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        return true;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return true;
                    }
                // 電文の発生復旧フラグが、復旧の場合
                } else if (alarmInfoGroup.getHeHuFlg().isRest()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return true;
                    // テーブルの発生復旧フラグが、マスク中の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        return false;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return false;
                    }
                }
            }
        // 初期情報の場合
        } else if (alarmInfoGroup.getKeihodtSbt().isInit()) {
            // マスクなし（基盤異常）
            if (alarmInfoGroup.getMsgKind().isSubstrtTrbl()) {
                // 電文の発生復旧フラグが、発生の場合
                if (alarmInfoGroup.getHeHuFlg().isGen()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return false;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return true;
                    }
                // 電文の発生復旧フラグが、なしの場合
                } else if (alarmInfoGroup.getHeHuFlg().isNull()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return true;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return false;
                    }
                }
                // マスクあり（それ以外）
            } else {
                // 電文の発生復旧フラグが、発生の場合
                if (alarmInfoGroup.getHeHuFlg().isGen()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return false;
                    // テーブルの発生復旧フラグが、マスク中の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        return true;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return true;
                    }
                // 電文の発生復旧フラグが、なしの場合
                } else if (alarmInfoGroup.getHeHuFlg().isNull()) {
                    // テーブルの発生復旧フラグが、発生の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        return true;
                    // テーブルの発生復旧フラグが、マスク中の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        return false;
                    // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        return false;
                    }
                }
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 電文の編集。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoGroup 警報情報電文
     * @param editAlarmInfoGroup 警報情報電文
     * @param commTrblAlarmGetBO 警報情報電文
     * @param conn 警報情報電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void setMagEdit(AbstractAlarmInfoGroup alarmInfoGroup,
            AbstractEditAlarmInfoGroup editAlarmInfoGroup,
            CommTrblAlarmGetBO commTrblAlarmGetBO,
            DBConnection conn)
        throws BusinessComponentException {

        // 編集電文の編集
        long newKeihoId = NullValueConstants.LONG_NULL;
        // 警報IDを採番
        try {
            newKeihoId = OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME_SET);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 通信異常情報の場合
        if (alarmInfoGroup.getKeihodtSbt().isChg()) {
            // 編集用警報情報（発生復旧フラグの値を電文の発生・復旧フラグと同値）
            editAlarmInfoGroup.setHanteiHeHuFlg(alarmInfoGroup.getHeHuFlg().getValue());
            // 編集用警報情報（警報ＩＤ）
            editAlarmInfoGroup.setKeihoId(newKeihoId);
            // 電文の発生復旧フラグが、復旧の場合のみ
            if (alarmInfoGroup.getHeHuFlg().isRest()) {
                // 編集用警報情報（発生中警報ＩＤ）
                editAlarmInfoGroup.setHAKeihoId(commTrblAlarmGetBO.getKeihoId());
            }
            // マスクなし（ＭＵＲＥ・基盤異常）
            if (alarmInfoGroup.getMsgKind().isMureComm() || alarmInfoGroup.getMsgKind().isSubstrtTrbl()) {
                // 編集用警報情報（通信異常マスク中フラグ・マスクなし）
                editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.NORMAL);
                // 編集用警報情報（配信対象区分・未確認）
                editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
            // マスクあり（それ以外）
            } else {
                // 電文の発生復旧フラグが、発生の場合
                if (alarmInfoGroup.getHeHuFlg().isGen()) {
                    // テーブルの発生復旧フラグが、マスク中の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        // 編集用警報情報（通信異常マスク中フラグ・マスクあり）
                        editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.MASK);
                        // 編集用警報情報（配信対象区分・確認済み）
                        editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                        // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        // 編集用警報情報（通信異常マスク中フラグ・マスクなし）
                        editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.NORMAL);
                        // 編集用警報情報（配信対象区分・未確認）
                        editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
                    }
                // 電文の発生復旧フラグが、復旧の場合
                } else if (alarmInfoGroup.getHeHuFlg().isRest()) {
                    // 編集用警報情報（通信異常マスク中フラグ・マスクあり）
                    editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.MASK);
                    // 編集用警報情報（配信対象区分・未確認）
                    editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
                }
            }
        // 初期情報の場合
        } else if (alarmInfoGroup.getKeihodtSbt().isInit()) {
            // 電文の発生復旧フラグが、発生の場合のみ
            if (alarmInfoGroup.getHeHuFlg().isGen()) {
                // 編集用警報情報（発生復旧フラグの値を電文の発生・復旧フラグと同値）
                editAlarmInfoGroup.setHanteiHeHuFlg(alarmInfoGroup.getHeHuFlg().getValue());
            // 電文の発生復旧フラグが、なしの場合のみ
            } else {
                // 編集用警報情報（発生復旧フラグの値を復旧）
                editAlarmInfoGroup.setHanteiHeHuFlg(HeHuFlgConstants.RESTORATION);
            }
            // 編集用警報情報（警報ＩＤ）
            editAlarmInfoGroup.setKeihoId(newKeihoId);
            // 電文の発生復旧フラグが、なしの場合のみ
            if (alarmInfoGroup.getHeHuFlg().isNull()) {
                // 編集用警報情報（発生中警報ＩＤ）
                editAlarmInfoGroup.setHAKeihoId(commTrblAlarmGetBO.getKeihoId());
            }
            // マスクなし（基盤異常）
            if (alarmInfoGroup.getMsgKind().isSubstrtTrbl()) {
                // 編集用警報情報（通信異常マスク中フラグ・マスクなし）
                editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.NORMAL);
                // 編集用警報情報（配信対象区分・未確認）
                editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
            // マスクあり（それ以外）
            } else {
                // 電文の発生復旧フラグが、発生の場合
                if (alarmInfoGroup.getHeHuFlg().isGen()) {
                    // テーブルの発生復旧フラグが、マスク中の場合
                    if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                        // 編集用警報情報（通信異常マスク中フラグ・マスクあり）
                        editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.MASK);
                        // 編集用警報情報（配信対象区分・確認済み）
                        editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                        // テーブルの発生復旧フラグが、復旧済の場合
                    } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                        // 編集用警報情報（通信異常マスク中フラグ・マスクなし）
                        editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.NORMAL);
                        // 編集用警報情報（配信対象区分・未確認）
                        editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
                    }
                // 電文の発生復旧フラグが、なしの場合
                } else if (alarmInfoGroup.getHeHuFlg().isNull()) {
                    // 編集用警報情報（通信異常マスク中フラグ・マスクあり）
                    editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.MASK);
                    // 編集用警報情報（配信対象区分・未確認）
                    editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
                }
            }
        }
    }
}

/*
 * $Log: CommonMsgEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
