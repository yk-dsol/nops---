package jp.co.ntt_f.ops.base.services.eis.outbound;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.MessageFormat;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 発呼の設定ファイルを生成するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/01/10 CWK2-0091PT 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 友彦
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
final class OutBoundConfigCreater {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OutBoundConfigCreater.java,v 1.2 2017/06/20 04:33:10 h-koike Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OutBoundConfigCreater.class);

    /**
     * 設定ファイルのパスです。
     */
    private static final String CONFIG_PATH = "config";

    /**
     * ファイルをコピーする際のエンコードです。
     */
    private static final String COPY_ENCODE = "UTF-8";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 外部からのインスタンス生成の抑止。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private OutBoundConfigCreater() {
    }

    /**
     * <p>[概 要] 発呼の設定ファイルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress IP アドレス
     * @param eisApplicationPrefix EIS アプリケーション名の接頭辞
     * @param connectionFactoryPrefix コネクションファクトリ名の接頭辞
     * @throws OutBoundManagerException 例外が発生した場合
     */
    static void createConfig(
        String ipAddress,
        String eisApplicationPrefix,
        String connectionFactoryPrefix
    )   throws OutBoundManagerException
    {

        boolean isDebug = MHH.isDebug();

        if (isDebug) {
            MHH.debug("invoked createConfig. "
                + "ipAddress = [" + ipAddress + "], "
                + "eisApplicationPrefix = [" + eisApplicationPrefix + "], "
                + "connectionFactoryPrefix = [" + connectionFactoryPrefix + "]"
            );
        }

        // Raspberryのインストールディレクトリを取得する
        String raspberryHome = System.getProperty("raspberry.home");

        // アプリケーション名を取得する
        String appName = AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME);

        // コピー元の設定ファイル名を編集する
        StringBuffer srcBuffer = new StringBuffer();
        srcBuffer.append(raspberryHome);
        srcBuffer.append(File.separatorChar);
        srcBuffer.append(appName);
        srcBuffer.append(File.separatorChar);
        srcBuffer.append(CONFIG_PATH);
        srcBuffer.append(File.separatorChar);
        srcBuffer.append(connectionFactoryPrefix);
        srcBuffer.append(".xml");

        String srcConfigFileName = new String(srcBuffer);

        // EISアプリケーション名を編集する
        String eisAppName
            = OutBoundEisApplicationUtil.getEisApplicationName(ipAddress, eisApplicationPrefix);

        // 設定ファイルのコピー先となるディレクトリ名を編集する
        StringBuffer destBuffer = new StringBuffer();
        destBuffer.append(raspberryHome);
        destBuffer.append(File.separatorChar);
        destBuffer.append(eisAppName);
        destBuffer.append(File.separatorChar);
        destBuffer.append(CONFIG_PATH);

        String destConfigPath = new String(destBuffer);

        // コピー先の設定ファイル名を編集する
        destBuffer.append(File.separatorChar);
        destBuffer.append(connectionFactoryPrefix);
        destBuffer.append(".xml");

        String destConfigFileName = new String(destBuffer);

        File destDir = new File(destConfigPath);
        boolean createConfigFile = true;

        // すでに設定ファイルが作成されているかどうかチェックする
        if (destDir.exists() && destDir.isDirectory()) {
            long srcConfigFileLastModified = new File(srcConfigFileName).lastModified();
            long destConfigFileLastModified = new File(destConfigFileName).lastModified();

            // コピー元の設定ファイルのほうが新しければ設定ファイルを再作成する
            createConfigFile = (srcConfigFileLastModified > destConfigFileLastModified);
        } else {
            // まだ設定ファイルが作成されていない場合は設定ファイルの
            // コピー先となるディレクトリを新規作成する
            destDir.mkdirs();
        }

        if (createConfigFile) {
            // 設定ファイルをコピーする
            copyFile(srcConfigFileName, destConfigFileName);

            // 設定ファイル内のプレースホルダをIPアドレスで置換する
            setIpToOutBoundConfig(destConfigFileName, ipAddress);
        }

        if (isDebug && createConfigFile) {
            MHH.debug("created OutBoundConfig. "
                + "ipAddress = [" + ipAddress + "], "
                + "eisApplicationPrefix = [" + eisApplicationPrefix + "], "
                + "connectionFactoryPrefix = [" + connectionFactoryPrefix + "]"
            );
        }

    }

    /**
     * <p>[概 要] ファイルをコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param srcFileName コピー元のファイル名
     * @param destFileName コピー先のファイル名
     * @throws OutBoundManagerException ファイルのコピーに失敗した場合
     */
    private static void copyFile(String srcFileName, String destFileName)
        throws OutBoundManagerException
    {

        BufferedReader reader = null;
        BufferedWriter writer = null;
        //III-V1-4 対応 追加開始
        FileInputStream fileInputStream = null;
        FileOutputStream fileOutputStream = null;
        InputStreamReader inputStreamReder = null;
        OutputStreamWriter outputStreamWriter = null;
        //III-V1-4 対応 追加終了

        try {
            //III-V1-4 対応 変更開始
            //reader = new BufferedReader(new InputStreamReader(new FileInputStream(srcFileName), COPY_ENCODE));
            //writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(destFileName), COPY_ENCODE));
            fileInputStream = new FileInputStream(srcFileName);
            inputStreamReder = new InputStreamReader(fileInputStream, COPY_ENCODE);
            reader = new BufferedReader(inputStreamReder);
            fileOutputStream = new FileOutputStream(destFileName);
            outputStreamWriter = new OutputStreamWriter(fileOutputStream, COPY_ENCODE);
            writer = new BufferedWriter(outputStreamWriter);
            //III-V1-4 対応 変更終了
            String line = null;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException ioEx) {
            throw new OutBoundManagerException(ioEx.getMessage(), ioEx);
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException readerCloseEx) {
                }
            }
            //III-V1-4 対応 追加開始
            if(inputStreamReder != null) {
                try {
                    inputStreamReder.close();
                } catch(IOException e) {
                }
            }
            if(fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch(IOException e) {
                }
            }
            //III-V1-4 対応 追加終了

            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException writerCloseEx) {
                }
            }
            //III-V1-4 対応 追加開始
            if(outputStreamWriter != null) {
                try {
                    outputStreamWriter.close();
                } catch(IOException e) {
                }
            }
            if(fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch(IOException e) {
                }
            }
            //III-V1-4 対応 追加終了

        }

    }

    /**
     * <p>[概 要] 発呼の設定ファイルに IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param configFileName 設定ファイルのパスを含めたファイル名
     * @param ipAddress IP アドレス
     * @throws OutBoundManagerException IP アドレスの設定に失敗した場合
     */
    private static void setIpToOutBoundConfig(String configFileName, String ipAddress)
        throws OutBoundManagerException
    {

        BufferedReader reader = null;
        BufferedWriter writer = null;
        //III-V1-4 対応 追加開始
        FileInputStream fileInputStream = null;
        FileOutputStream fileOutputStream = null;
        InputStreamReader inputStreamReder = null;
        OutputStreamWriter outputStreamWriter = null;
        //III-V1-4 対応 追加終了

        try {
            //III-V1-4 対応 変更開始
            //reader = new BufferedReader(new InputStreamReader(new FileInputStream(configFileName), COPY_ENCODE));
            fileInputStream = new FileInputStream(configFileName);
            inputStreamReder = new InputStreamReader(fileInputStream, COPY_ENCODE);
            reader = new BufferedReader(inputStreamReder);
            //III-V1-4 対応 変更終了
            String line = null;
            Object[] parameters = {ipAddress};
            StringBuffer sb = new StringBuffer();
            String lineSeparator = System.getProperty("line.separator");
            while ((line = reader.readLine()) != null) {
                MessageFormat format = new MessageFormat(line);
                sb.append(format.format(parameters));
                sb.append(lineSeparator);
            }
            reader.close();
            reader = null;

            //III-V1-4 対応 変更開始
            //writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(configFileName), COPY_ENCODE));
            fileOutputStream = new FileOutputStream(configFileName);
            outputStreamWriter = new OutputStreamWriter(fileOutputStream, COPY_ENCODE);
            writer = new BufferedWriter(outputStreamWriter);
            //III-V1-4 対応 変更終了
            writer.write(new String(sb));
            writer.close();
        } catch (IOException ioEx) {
            throw new OutBoundManagerException(ioEx.getMessage(), ioEx);
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException readerCloseEx) {
                }
            }
            //III-V1-4 対応 追加開始
            if(inputStreamReder != null) {
                try {
                    inputStreamReder.close();
                } catch(IOException e) {
                }
            }
            if(fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch(IOException e) {
                }
            }
            //III-V1-4 対応 追加終了

            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException writerCloseEx) {
                }
            }
            //III-V1-4 対応 追加開始
            if(outputStreamWriter != null) {
                try {
                    outputStreamWriter.close();
                } catch(IOException e) {
                }
            }
            if(fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch(IOException e) {
                }
            }
            //III-V1-4 対応 追加終了
        }

    }

}

/*
 * $Log: OutBoundConfigCreater.java,v $
 * Revision 1.2  2017/06/20 04:33:10  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
